"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the protocol.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Given
    grid_size = (20, 15)
    cell_size = 20
    initial_speed = 10
    
    # When
    game = Game(grid_size, cell_size, initial_speed)
    
    # Then
    assert game is not None
    assert game._grid_size == grid_size
    assert game._cell_size == cell_size
    assert game._initial_speed == initial_speed
    assert game._score == 0
    assert game._game_over == False
    assert game._paused == False


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    # Given
    initial_position = [(10, 7), (9, 7), (8, 7)]
    initial_direction = (1, 0)
    
    # When
    snake = Snake(initial_position, initial_direction)
    
    # Then
    assert snake is not None
    assert snake.segments == initial_position
    assert snake.head == initial_position[0]
    assert snake._direction == initial_direction
    assert snake._growth_pending == 0


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    # Given
    grid_size = (20, 15)
    cell_size = 20
    
    # When
    food = Food(grid_size, cell_size)
    
    # Then
    assert food is not None
    assert food._grid_size == grid_size
    assert food._cell_size == cell_size
    assert food.is_eaten == True
    assert food.position == (0, 0)


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    # Given & When
    collision = Collision()
    
    # Then
    assert collision is not None


def test_snake_movement():
    """Test that the Snake can move properly."""
    # Given
    initial_position = [(10, 7), (9, 7), (8, 7)]
    snake = Snake(initial_position)
    
    # When
    snake.move()
    
    # Then
    expected_position = [(11, 7), (10, 7), (9, 7)]
    assert snake.segments == expected_position


def test_snake_growth():
    """Test that the Snake can grow properly."""
    # Given
    initial_position = [(10, 7), (9, 7), (8, 7)]
    snake = Snake(initial_position)
    
    # When
    snake.grow()
    snake.move()
    
    # Then
    expected_position = [(11, 7), (10, 7), (9, 7), (8, 7)]
    assert snake.segments == expected_position


def test_food_generation():
    """Test that Food can generate at valid positions."""
    # Given
    grid_size = (20, 15)
    food = Food(grid_size)
    snake_segments = [(10, 7), (9, 7), (8, 7)]
    
    # When
    food.generate_food(snake_segments)
    
    # Then
    assert food.is_eaten == False
    assert food.position not in snake_segments


def test_wall_collision():
    """Test that wall collision detection works correctly."""
    # Given
    grid_size = (20, 15)
    
    # When & Then
    assert Collision.check_wall_collision((0, 0), grid_size) == False
    assert Collision.check_wall_collision((-1, 0), grid_size) == True
    assert Collision.check_wall_collision((20, 0), grid_size) == True
    assert Collision.check_wall_collision((0, -1), grid_size) == True
    assert Collision.check_wall_collision((0, 15), grid_size) == True


def test_self_collision():
    """Test that self collision detection works correctly."""
    # Given
    snake_segments = [(10, 7), (9, 7), (8, 7), (10, 7)]  # Head collides with body
    
    # When & Then
    assert Collision.check_self_collision(snake_segments) == True
    
    # Given - No collision case
    snake_segments_no_collision = [(10, 7), (9, 7), (8, 7), (7, 7)]
    
    # When & Then
    assert Collision.check_self_collision(snake_segments_no_collision) == False


def test_food_collision():
    """Test that food collision detection works correctly."""
    # Given
    snake_head = (10, 7)
    food_position = (10, 7)
    
    # When & Then
    assert Collision.check_food_collision(snake_head, food_position) == True
    
    # Given - No collision case
    snake_head = (10, 7)
    food_position = (11, 7)
    
    # When & Then
    assert Collision.check_food_collision(snake_head, food_position) == False


def test_game_run_method_exists():
    """Test that the Game class has a run_game method."""
    # Given
    game = Game()
    
    # When & Then
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))


def test_main_function_importable():
    """Test that the main function from Main.py is importable."""
    # Given & When
    try:
        from Main import main
        # Then
        assert main is not None
        assert callable(main)
    except ImportError:
        # If Main.py is not importable, fail the test
        assert False, "Main.py main function is not importable"


def test_main_function_runs_without_error():
    """Test that the main function can be called without error (mocked)."""
    # Given
    with patch('sys.exit') as mock_exit:
        with patch('python_snake_game.game.Game') as mock_game_class:
            # Mock the Game instance to avoid actual pygame initialization
            mock_game_instance = MagicMock()
            mock_game_instance.run_game.return_value = "win"
            mock_game_class.return_value = mock_game_instance
            
            # When
            from Main import main
            
            # Then
            result = main()
            assert result == "win"
            mock_game_class.assert_called_once()
            mock_game_instance.run_game.assert_called_once()
            mock_exit.assert_called_once_with("win")


def test_package_imports():
    """Test that all package imports work correctly."""
    # Given & When
    try:
        from python_snake_game import Game, Snake, Food, Collision
        # Then
        assert Game is not None
        assert Snake is not None
        assert Food is not None
        assert Collision is not None
    except ImportError as e:
        # If any import fails, fail the test
        assert False, f"Package import failed: {e}"