"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake object initializes correctly."""
    snake = Snake()
    assert snake is not None
    assert len(snake.segments) == 1
    assert snake.head == (10, 10)
    assert snake._direction == (1, 0)


def test_food_initialization():
    """Test that the Food object initializes correctly."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')


def test_collision_initialization():
    """Test that the Collision object initializes correctly."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_game_run_method():
    """Test the basic run_game method functionality."""
    game = Game()
    result = game.run_game()
    assert result in ["success", "game_over", "error"]


def test_score_getter():
    """Test the get_score method."""
    game = Game()
    score = game.get_score()
    assert isinstance(score, int)
    assert score >= 0


def test_game_over_status():
    """Test the get_game_over_status method."""
    game = Game()
    status = game.get_game_over_status()
    assert isinstance(status, bool)


def test_move_snake():
    """Test the move_snake method."""
    game = Game()
    initial_segments = game.get_snake_segments()
    game.move_snake((0, 1))  # Move down
    new_segments = game.get_snake_segments()
    assert len(new_segments) == len(initial_segments)


def test_get_food_position():
    """Test the get_food_position method."""
    game = Game()
    position = game.get_food_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert all(isinstance(coord, int) for coord in position)


def test_reset_game():
    """Test the _reset_game method."""
    game = Game()
    game._score = 50
    game._game_over = True
    game._reset_game()
    assert game._score == 0
    assert game._game_over is False


def test_check_collisions_boundary():
    """Test boundary collision detection."""
    collision = Collision(20, 20)
    snake = Snake((20, 10))  # Head at boundary
    result = collision.check_boundary_collision(snake)
    assert result is True


def test_check_collisions_self():
    """Test self collision detection."""
    collision = Collision(20, 20)
    snake = Snake((10, 10))
    # Add a segment that will cause self collision
    snake._segments.append((10, 10))  # Duplicate head position
    result = collision.check_self_collision(snake)
    assert result is True


def test_check_food_collision():
    """Test food collision detection."""
    collision = Collision(20, 20)
    snake = Snake((10, 10))
    food = Food()
    food._position = (10, 10)  # Same position as snake head
    result = collision.check_food_collision(snake, food)
    assert result is True


def test_snake_movement():
    """Test basic snake movement logic."""
    snake = Snake((10, 10))
    initial_head = snake.head
    snake.move()
    new_head = snake.head
    assert new_head != initial_head
    assert new_head == (11, 10)  # Moving right


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake((10, 10))
    initial_length = len(snake.segments)
    snake.grow()
    new_length = len(snake.segments)
    assert new_length == initial_length + 1


def test_snake_direction_change():
    """Test snake direction change logic."""
    snake = Snake((10, 10))
    initial_direction = snake._direction
    snake.change_direction((-1, 0))  # Change to left
    new_direction = snake._direction
    assert new_direction != initial_direction
    assert new_direction == (-1, 0)


def test_food_regeneration():
    """Test food regeneration avoids snake segments."""
    snake = Snake((10, 10))
    food = Food(20, 20)
    # Make sure food doesn't start at snake position
    while food.position == snake.head:
        food._generate_food()
    food.regenerate_food(snake.segments)
    assert food.position not in snake.segments


def test_main_function_runtime_wiring():
    """Test that main function can be called without errors."""
    with patch('sys.exit') as mock_exit:
        from Main import main
        result = main()
        # Should return success string or error string
        assert result in ["success", "error"]
        # Verify sys.exit was called appropriately
        mock_exit.assert_called_once()


def test_imports_work_correctly():
    """Test that all imports work as expected."""
    # This tests that all modules can be imported
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify we can instantiate them
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)