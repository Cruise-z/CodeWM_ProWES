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
    assert snake.head == (120, 100)  # 20 pixels per segment
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (120, 120)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (100, 120)
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (100, 100)


def test_snake_growth():
    """Test that Snake grows when grow() is called."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    initial_length = snake.length
    snake.grow()
    new_length = snake.length
    
    assert new_length == initial_length + 1


def test_food_generation():
    """Test that Food generates positions within the grid."""
    grid_width = 10
    grid_height = 10
    segment_size = 20
    
    food = Food(grid_width, grid_height, segment_size)
    
    # Check that food position is within valid range
    x, y = food.get_position()
    assert 0 <= x < grid_width * segment_size
    assert 0 <= y < grid_height * segment_size


def test_collision_detection():
    """Test that Collision detects various collision scenarios."""
    grid_width = 20
    grid_height = 15
    segment_size = 20
    
    collision_handler = Collision(grid_width, grid_height, segment_size)
    
    # Test food collision
    snake_head = (40, 40)  # At position (2, 2) in grid units
    food_position = (40, 40)
    snake_positions = [(40, 40), (20, 40), (0, 40)]
    
    result = collision_handler.check_collision(snake_head, food_position, snake_positions)
    assert result["food_eaten"] is True
    assert result["wall_collision"] is False
    assert result["self_collision"] is False
    
    # Test wall collision
    snake_head = (-20, 40)  # Out of left boundary
    food_position = (100, 100)
    snake_positions = [(40, 40), (20, 40), (0, 40)]
    
    result = collision_handler.check_collision(snake_head, food_position, snake_positions)
    assert result["food_eaten"] is False
    assert result["wall_collision"] is True
    assert result["self_collision"] is False
    
    # Test self collision
    snake_head = (40, 40)  # Same as first segment
    food_position = (100, 100)
    snake_positions = [(40, 40), (20, 40), (40, 40)]  # Head collides with body
    
    result = collision_handler.check_collision(snake_head, food_position, snake_positions)
    assert result["food_eaten"] is False
    assert result["wall_collision"] is False
    assert result["self_collision"] is True


def test_game_initialization():
    """Test that Game can be initialized with default parameters."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.running is False


@patch('pygame.display.set_mode')
@patch('pygame.font.Font')
def test_game_run_without_pygame(mock_font, mock_display):
    """Test that Game can be instantiated and run without actual Pygame initialization."""
    # Mock the pygame components to avoid actual graphics initialization
    mock_display.return_value = MagicMock()
    mock_font.return_value = MagicMock()
    
    # Create a game instance
    game = Game(screen_width=400, screen_height=300, grid_width=20, grid_height=15)
    
    # Verify game initialization
    assert game.screen_width == 400
    assert game.screen_height == 300
    assert game.segment_size == 20
    assert game.score == 0
    assert game.running is False
    
    # Test snake initialization
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Test that we can access game components
    assert hasattr(game, 'handle_events')
    assert hasattr(game, 'update')
    assert hasattr(game, 'draw')
    assert hasattr(game, 'run_game')
    
    # Test basic snake functionality
    assert game.snake.head == (200, 150)  # Center of screen
    assert game.snake.length == 1
    assert game.snake.direction == (1, 0)
    
    # Test food generation
    food_pos = game.food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    assert food_pos[0] % 20 == 0  # Multiple of segment size
    assert food_pos[1] % 20 == 0  # Multiple of segment size