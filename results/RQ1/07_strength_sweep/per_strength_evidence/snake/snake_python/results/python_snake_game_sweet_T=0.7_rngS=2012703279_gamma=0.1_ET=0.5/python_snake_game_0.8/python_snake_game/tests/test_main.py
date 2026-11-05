"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules
can be imported and work together correctly without UI dependencies.
"""

import sys
from unittest.mock import patch, MagicMock

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game properties are set correctly
    assert game.score == 0
    assert game.game_over is False
    
    # Verify snake, food, and collision objects are created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial snake length
    assert len(game._snake.body) == 3  # Default initial length


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake with initial position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.head == (5, 5)
    assert snake.body == initial_position
    
    # Move the snake right
    snake.change_direction(Direction.RIGHT)
    snake.move()
    
    # Verify new head position
    assert snake.head == (6, 5)
    
    # Verify body shifted correctly
    assert snake.body == [(6, 5), (5, 5), (4, 5)]


def test_food_generation():
    """Test food generation functionality."""
    # Create food with a specific grid size
    food = Food(10, 10)
    
    # Verify initial position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food and verify it's different
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Positions should be different (very unlikely to be the same)
    assert old_pos != new_pos


def test_collision_detection():
    """Test collision detection functionality."""
    # Create a collision detector
    collision = Collision(10, 10)
    
    # Create a snake that won't collide with itself
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Create food at a different position
    food = Food(10, 10)
    food._position = (7, 5)  # Set a known position
    
    # Test collision with food (should be true)
    assert collision.check_collision(snake, food) is True
    
    # Change food position to not collide
    food._position = (9, 9)
    assert collision.check_collision(snake, food) is False
    
    # Test boundary collision (snake head at boundary)
    boundary_snake = Snake([(0, 5)])
    assert collision.check_boundary_collision(boundary_snake) is True
    
    # Test self collision (snake collides with itself)
    self_colliding_snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    assert collision.check_self_collision(self_colliding_snake) is True


def test_game_over_conditions():
    """Test game over conditions."""
    # Create a collision detector
    collision = Collision(10, 10)
    
    # Test boundary collision
    boundary_snake = Snake([(0, 5)])
    assert collision.check_game_over(boundary_snake) is True
    
    # Test self collision
    self_colliding_snake = Snake([(5, 5), (4, 5), (5, 5)])
    assert collision.check_game_over(self_colliding_snake) is True
    
    # Test no collision
    normal_snake = Snake([(5, 5), (4, 5), (3, 5)])
    assert collision.check_game_over(normal_snake) is False


def test_main_function_runtime_wiring():
    """Test that the main function can be called without errors."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.quit') as mock_quit, \
         patch('pygame.event.get') as mock_events:
        
        # Setup mocks
        mock_init.return_value = None
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Create a game instance
        game = Game()
        
        # Mock the update and draw methods to avoid actual rendering
        with patch.object(game, '_update_game_state'), \
             patch.object(game, '_draw'):
            
            # Call run_game (this should not raise an exception)
            result = game.run_game()
            
            # Should return None since we quit immediately
            assert result is None