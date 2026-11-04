"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring that the protocol requirements
are met and the core functionality works as expected.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that Game class initializes correctly with default parameters."""
    game = Game()
    
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_size == 20
    assert game._initial_speed == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False
    assert game._paused is False
    assert game._speed == 10


def test_snake_movement():
    """Test that Snake can move and grow correctly."""
    snake = Snake((100, 100))
    
    # Initial position should be at (100, 100)
    assert snake.get_position() == (100, 100)
    
    # Move snake
    snake.move()
    
    # After move, head should be at (110, 100) since default direction is (10, 0)
    assert snake.get_position() == (110, 100)
    
    # Grow snake
    snake.grow()
    
    # Body should have 2 segments now
    body = snake.get_body()
    assert len(body) == 2
    assert body[0] == (110, 100)  # Head
    assert body[1] == (100, 100)  # Tail


def test_food_generation():
    """Test that Food can be generated and positioned correctly."""
    food = Food(800, 600, 20)
    
    # Food position should be within grid bounds
    pos = food.get_position()
    assert 0 <= pos[0] <= 780  # Max x position within screen width
    assert 0 <= pos[1] <= 580  # Max y position within screen height
    assert pos[0] % 20 == 0   # Position should align to grid
    assert pos[1] % 20 == 0   # Position should align to grid


def test_collision_detection():
    """Test that Collision detection works correctly."""
    collision = Collision(800, 600, 20)
    
    # Create a snake at the top-left corner
    snake = Snake((0, 0))
    
    # Create food at the same position as snake
    food = Food(800, 600, 20)
    food._position = (0, 0)
    
    # Check food collision
    assert collision.check_food_collision(snake, food) is True
    
    # Create snake at boundary position
    snake_boundary = Snake((-10, 0))
    
    # Check boundary collision
    assert collision.check_boundary_collision(snake_boundary) is True
    
    # Create snake that collides with itself (head at (100, 100))
    snake_self = Snake((100, 100))
    snake_self._body = [(100, 100), (90, 100), (100, 100)]  # Head collides with body
    
    # Check self collision
    assert collision.check_self_collision(snake_self) is True


def test_game_loop_integration():
    """Test basic integration of game components in a simulated game loop."""
    game = Game(800, 600, 20, 10)
    
    # Mock the pygame components to avoid actual display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events:
        
        # Setup mocks
        mock_screen = MagicMock()
        mock_display.return_value = mock_screen
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock events to simulate game ending conditions
        mock_events.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Mock pygame.quit to prevent actual exit
        with patch('pygame.quit'):
            # Run game (this will be a very brief simulation)
            result = game.run_game()
            
            # Verify that the method returns a string
            assert isinstance(result, str)
            # Verify that it contains expected game over message
            assert "Game Over!" in result


def test_headless_functionality():
    """Test that core game logic works without GUI dependencies."""
    # Test snake movement without pygame
    snake = Snake((100, 100))
    initial_body = snake.get_body()
    
    # Move snake
    snake.move()
    after_move_body = snake.get_body()
    
    # Verify snake moved correctly
    assert len(after_move_body) == len(initial_body)
    assert after_move_body[0] == (110, 100)  # Head moved right
    
    # Test food regeneration logic
    food = Food(800, 600, 20)
    original_position = food.get_position()
    
    # Create snake body that would block food placement
    snake_body = [(original_position[0], original_position[1])]
    
    # Regenerate food - this should find a new position
    food.regenerate_food(snake_body)
    
    # New position should be different from original
    new_position = food.get_position()
    assert new_position != original_position


def test_score_and_speed_updates():
    """Test that score and speed update correctly when food is eaten."""
    game = Game(800, 600, 20, 10)
    
    # Simulate eating food by directly manipulating game state
    # Set up collision to trigger food consumption
    game._snake = Snake((100, 100))
    game._food = Food(800, 600, 20)
    game._food._position = (100, 100)  # Place food where snake head is
    
    # Manually check and process the food collision
    collisions = game._collision.check_collisions(game._snake, game._food)
    
    # Verify that food collision was detected
    assert 'food' in collisions
    
    # Update game state to simulate eating food
    game._update_game_state()
    
    # Verify score increased
    assert game._score == 10
    
    # Verify snake grew
    assert len(game._snake.get_body()) == 2
    
    # Verify speed increased
    assert game._speed == 11