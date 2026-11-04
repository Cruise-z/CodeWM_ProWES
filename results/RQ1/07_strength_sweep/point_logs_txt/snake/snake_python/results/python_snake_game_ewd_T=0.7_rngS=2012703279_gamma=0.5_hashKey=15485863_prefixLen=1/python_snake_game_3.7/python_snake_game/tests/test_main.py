"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default values."""
    game = Game()
    
    assert game is not None
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._game_over is False
    assert game._score == 0


def test_snake_initialization():
    """Test that the Snake class can be initialized with default values."""
    initial_pos = (10, 7)
    initial_dir = (1, 0)
    snake = Snake(initial_pos, initial_dir)
    
    assert snake is not None
    assert snake.get_head() == initial_pos
    assert snake.get_direction() == initial_dir
    assert len(snake.get_body()) == 1


def test_food_initialization():
    """Test that the Food class can be initialized with default values."""
    grid_width = 20
    grid_height = 15
    food = Food(grid_width, grid_height)
    
    assert food is not None
    pos = food.get_position()
    assert 0 <= pos[0] < grid_width
    assert 0 <= pos[1] < grid_height


def test_collision_initialization():
    """Test that the Collision class can be instantiated."""
    collision = Collision()
    
    assert collision is not None


def test_game_run_method_signature():
    """Test that the Game class has the expected run_game method."""
    game = Game()
    
    # Should have run_game method
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))


def test_snake_movement():
    """Test that the Snake can move in the correct direction."""
    initial_pos = (10, 7)
    initial_dir = (1, 0)
    snake = Snake(initial_pos, initial_dir)
    
    # Store initial head position
    initial_head = snake.get_head()
    
    # Move the snake
    snake.move()
    
    # Head should have moved one step in the direction
    new_head = snake.get_head()
    assert new_head == (initial_head[0] + initial_dir[0], 
                       initial_head[1] + initial_dir[1])


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    initial_pos = (10, 7)
    snake = Snake(initial_pos)
    
    # Get initial body length
    initial_length = len(snake.get_body())
    
    # Grow the snake
    snake.grow()
    
    # Move to consume the growth
    snake.move()
    
    # Body should have grown by one
    new_length = len(snake.get_body())
    assert new_length == initial_length + 1


def test_food_generation():
    """Test that Food generates new positions."""
    grid_width = 20
    grid_height = 15
    food = Food(grid_width, grid_height)
    
    # Get initial position
    initial_pos = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (very likely)
    new_pos = food.get_position()
    assert new_pos != initial_pos


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple scenario for testing
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Test collision check method exists
    result = Collision.check_collision(snake, food, 10, 10)
    assert isinstance(result, dict)
    assert "head_collision" in result
    assert "wall_collision" in result
    assert "food_collision" in result


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    # Create a snake that will hit the wall
    snake = Snake((0, 0), (-1, 0))  # Moving left from (0,0)
    food = Food(10, 10)
    
    # Test collision check
    result = Collision.check_collision(snake, food, 10, 10)
    assert result["wall_collision"] is True
    
    # Test game over check
    game_over = Collision.check_game_over(snake, food, 10, 10)
    assert game_over is True


def test_food_eaten_detection():
    """Test that food eaten detection works correctly."""
    # Create snake at food position
    food_pos = (5, 5)
    snake = Snake(food_pos)
    food = Food(10, 10)
    food._position = food_pos  # Set food to same position as snake
    
    # Test food eaten detection
    eaten = Collision.check_food_eaten(snake, food)
    assert eaten is True


def test_game_reset():
    """Test that the game can be reset to initial state."""
    game = Game()
    
    # Modify some state
    game._score = 10
    game._game_over = True
    
    # Reset the game
    game.reset_game()
    
    # State should be reset
    assert game._score == 0
    assert game._game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_main_function_importable():
    """Test that the main function can be imported without errors."""
    try:
        from Main import main
        assert callable(main)
    except ImportError:
        pytest.fail("Main module could not be imported")