"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and work together correctly without requiring a graphical environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all core modules can be imported successfully."""
    # This test ensures the imports work correctly
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with valid parameters."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    assert snake.head == initial_position
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Default direction is right


def test_snake_movement():
    """Test that Snake moves correctly in different directions."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (120, 100)  # Should move by segment_size (20)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (120, 120)


def test_snake_growth():
    """Test that Snake grows when grow() is called."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    initial_length = snake.length
    snake.grow()
    assert snake.length == initial_length + 1


def test_food_generation():
    """Test that Food can be initialized and generates positions."""
    grid_width = 20
    grid_height = 15
    food = Food(grid_width, grid_height)
    
    assert food.position is not None
    # Position should be within grid bounds (converted to pixel coordinates)
    x, y = food.position
    assert 0 <= x < grid_width * 20  # segment_size = 20
    assert 0 <= y < grid_height * 20


def test_collision_detection():
    """Test that Collision can detect various collision scenarios."""
    grid_width = 20
    grid_height = 15
    collision = Collision(grid_width, grid_height)
    
    # Test food collision
    snake_head = (40, 40)  # At position 2,2 in grid
    food_position = (40, 40)
    snake_positions = [(40, 40), (20, 40)]  # Head at food position
    
    result = collision.check_collision(snake_head, food_position, snake_positions)
    assert result["food_eaten"] is True
    assert result["wall_collision"] is False
    assert result["self_collision"] is False
    
    # Test wall collision
    snake_head = (-20, 40)  # Out of left boundary
    food_position = (40, 40)
    snake_positions = [(40, 40), (20, 40)]
    
    result = collision.check_collision(snake_head, food_position, snake_positions)
    assert result["food_eaten"] is False
    assert result["wall_collision"] is True
    assert result["self_collision"] is False
    
    # Test self collision
    snake_head = (20, 40)  # Same position as second segment
    food_position = (40, 40)
    snake_positions = [(20, 40), (20, 40)]  # Head collides with body
    
    result = collision.check_collision(snake_head, food_position, snake_positions)
    assert result["food_eaten"] is False
    assert result["wall_collision"] is False
    assert result["self_collision"] is True


def test_game_initialization():
    """Test that Game can be initialized with default parameters."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
def test_game_update(mock_clock, mock_flip, mock_event_get):
    """Test that Game.update() correctly processes game state."""
    # Mock pygame functions to avoid actual rendering
    mock_event_get.return_value = []
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    game = Game()
    
    # Mock snake to have a known position
    with patch.object(game.snake, 'get_positions') as mock_positions:
        with patch.object(game.snake, 'head', new_callable=MagicMock) as mock_head:
            with patch.object(game.food, 'get_position') as mock_food_pos:
                with patch.object(game.collision, 'check_collision') as mock_collision:
                    # Set up mocks
                    mock_positions.return_value = [(40, 40), (20, 40)]
                    mock_head.return_value = (40, 40)
                    mock_food_pos.return_value = (40, 40)
                    mock_collision.return_value = {
                        "food_eaten": True,
                        "wall_collision": False,
                        "self_collision": False
                    }
                    
                    # Call update
                    game.update()
                    
                    # Verify that snake grew and food was regenerated
                    assert game.score == 10
                    # We don't directly test the internal state changes here since
                    # they would require more complex mocking of the snake's internal state
                    # But we verify the method was called
                    mock_collision.assert_called_once()