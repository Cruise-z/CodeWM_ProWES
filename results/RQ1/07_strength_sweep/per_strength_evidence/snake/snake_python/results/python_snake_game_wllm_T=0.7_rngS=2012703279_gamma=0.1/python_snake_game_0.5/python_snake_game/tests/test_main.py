"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without relying on the UI components.
"""

import pytest
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30


def test_snake_initialization():
    """Test that the Snake class can be initialized with a starting position."""
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    
    assert snake.body == initial_position
    assert snake.head == (10, 10)
    assert snake.get_length() == 3


def test_snake_movement():
    """Test that the Snake moves in the correct direction."""
    initial_position = [(10, 10)]
    snake = Snake(initial_position)
    
    # Move right by default
    snake.move()
    assert snake.head == (11, 10)
    
    # Change direction and move
    snake.change_direction(Direction.UP)
    snake.move()
    assert snake.head == (11, 9)


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    initial_position = [(10, 10)]
    snake = Snake(initial_position)
    
    # Grow the snake
    snake.grow()
    snake.move()  # This should add a segment
    
    assert snake.get_length() == 2
    assert snake.head == (11, 10)


def test_food_initialization():
    """Test that the Food class can be initialized and generates a position."""
    food = Food(20, 15)
    
    # Position should be within grid bounds
    x, y = food.position
    assert 0 <= x < 20
    assert 0 <= y < 15


def test_food_generation():
    """Test that the Food class can generate a new position."""
    food = Food(10, 10)
    old_position = food.position
    
    # Generate new food position
    food.generate_food()
    new_position = food.position
    
    # Position should have changed (though technically could be the same)
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert 0 <= new_position[0] < 10
    assert 0 <= new_position[1] < 10


def test_food_eaten_check():
    """Test that the Food class correctly detects when it's eaten."""
    food = Food(20, 15)
    snake_head = food.position  # Food is at same position as snake head
    
    assert food.is_eaten(snake_head) is True
    
    # Move food to different position
    food.generate_food()
    new_position = food.position
    assert food.is_eaten(new_position) is True  # Should still be true since we're checking the same position


def test_collision_initialization():
    """Test that the Collision class can be initialized with grid dimensions."""
    collision = Collision(20, 15)
    
    assert collision._grid_width == 20
    assert collision._grid_height == 15


def test_wall_collision_detection():
    """Test wall collision detection for snake near boundaries."""
    # Create a snake near the edge of the grid
    snake = Snake([(0, 10)])  # Snake head at left edge
    collision = Collision(20, 15)
    
    # Check if collision occurs
    assert collision.check_wall_collision(snake) is True
    
    # Move snake inside grid
    snake.change_direction(Direction.RIGHT)
    snake.move()
    assert collision.check_wall_collision(snake) is False


def test_self_collision_detection():
    """Test self collision detection."""
    # Create a snake that will collide with itself
    snake = Snake([(10, 10), (11, 10), (12, 10), (11, 10)])  # Head intersects middle segment
    collision = Collision(20, 15)
    
    # Check if collision occurs
    assert collision.check_self_collision(snake) is True


def test_food_collision_detection():
    """Test food collision detection."""
    snake = Snake([(10, 10)])
    food = Food(20, 15)
    food._position = (10, 10)  # Put food at same position as snake head
    
    collision = Collision(20, 15)
    
    # Check if collision occurs
    assert collision.check_food_collision(snake, food) is True


def test_full_collision_check():
    """Test the combined collision check method."""
    # Test wall collision
    snake = Snake([(0, 10)])  # Near left boundary
    food = Food(20, 15)
    collision = Collision(20, 15)
    
    assert collision.check_collision(snake, food) is True
    
    # Test food collision
    snake = Snake([(10, 10)])
    food._position = (10, 10)
    assert collision.check_collision(snake, food) is True
    
    # Test no collision
    snake = Snake([(5, 5)])
    food._position = (15, 15)
    assert collision.check_collision(snake, food) is False


def test_game_state_updates():
    """Test that the game state updates correctly when snake eats food."""
    game = Game(20, 15, 30)
    
    # Manually set food to be at snake head position
    game._food._position = game._snake.head
    
    # Update game state (this would normally happen in the game loop)
    game._update_game_state()
    
    # Score should increase
    assert game.score == 1
    
    # Snake should have grown
    assert game._snake.get_length() == 2
    
    # Food should have been regenerated
    assert game._food.position != game._snake.head


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
def test_game_run_method(mock_clock, mock_display, mock_init):
    """Test that the game run method can be called without errors."""
    # Mock pygame functions to avoid actual display initialization
    mock_clock.return_value.tick.return_value = None
    mock_display.return_value.fill.return_value = None
    mock_display.return_value.blit.return_value = None
    mock_display.return_value.flip.return_value = None
    
    game = Game(20, 15, 30)
    
    # Mock the update_game_state method to prevent actual game logic
    with patch.object(game, '_update_game_state') as mock_update:
        # Mock the draw_game method to prevent actual drawing
        with patch.object(game, '_draw_game') as mock_draw:
            # Mock the event handling to simulate quitting immediately
            with patch('pygame.event.get') as mock_events:
                mock_events.return_value = [MagicMock(type=pygame.QUIT)]
                
                # Call run_game - this should not raise an exception
                result = game.run_game()
                
                # Should return None since game didn't actually end due to game over
                assert result is None