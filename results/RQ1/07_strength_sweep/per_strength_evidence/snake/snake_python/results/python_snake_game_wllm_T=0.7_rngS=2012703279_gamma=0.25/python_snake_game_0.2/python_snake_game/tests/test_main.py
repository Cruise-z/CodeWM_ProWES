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
    """Test that the Game class initializes correctly."""
    # Arrange
    screen_size = (800, 600)
    grid_size = (20, 20)
    initial_speed = 10
    
    # Act
    game = Game(screen_size, grid_size, initial_speed)
    
    # Assert
    assert game._screen_size == screen_size
    assert game._grid_size == grid_size
    assert game._initial_speed == initial_speed
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False
    assert game._paused is False


def test_snake_movement():
    """Test that the Snake class moves correctly."""
    # Arrange
    initial_position = (10, 10)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.head == (11, 10)  # Should move right by default
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that the Snake class grows correctly."""
    # Arrange
    initial_position = (10, 10)
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    snake.move()
    
    # Assert
    assert len(snake.segments) == 2  # Should have grown
    assert snake.head == (12, 10)  # Should have moved and grown


def test_food_generation():
    """Test that the Food class generates food correctly."""
    # Arrange
    grid_size = (20, 20)
    food = Food(grid_size)
    
    # Act
    original_position = food.position
    food._generate_food()
    
    # Assert
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < grid_size[0]
    assert 0 <= food.position[1] < grid_size[1]


def test_collision_detection():
    """Test that the Collision class detects collisions correctly."""
    # Arrange
    grid_size = (20, 20)
    collision = Collision(grid_size)
    
    # Act & Assert
    # Test food collision
    assert collision.check_food_collision((5, 5), (5, 5)) is True
    assert collision.check_food_collision((5, 5), (6, 5)) is False
    
    # Test self collision
    segments = [(5, 5), (4, 5), (3, 5)]
    assert collision.check_self_collision((5, 5), segments) is True
    assert collision.check_self_collision((6, 5), segments) is False
    
    # Test boundary collision
    assert collision.check_boundary_collision((5, 5)) is False
    assert collision.check_boundary_collision((-1, 5)) is True
    assert collision.check_boundary_collision((20, 5)) is True
    assert collision.check_boundary_collision((5, -1)) is True
    assert collision.check_boundary_collision((5, 20)) is True


def test_game_over_conditions():
    """Test that the Game class properly detects game over conditions."""
    # Arrange
    game = Game()
    
    # Mock snake and food to control behavior
    with patch.object(game._snake, 'head', (0, 0)):
        with patch.object(game._snake, 'segments', [(0, 0)]):
            with patch.object(game._food, 'position', (1, 1)):
                with patch.object(game._collision, 'check_collision') as mock_collision:
                    # Simulate self collision
                    mock_collision.return_value = {
                        "food": False,
                        "self": True,
                        "boundary": False
                    }
                    
                    # Act
                    game._update_game_state(10)
                    
                    # Assert
                    assert game._game_over is True
    
    # Reset game state
    game._game_over = False
    
    # Test boundary collision
    with patch.object(game._snake, 'head', (-1, 0)):
        with patch.object(game._snake, 'segments', [(0, 0)]):
            with patch.object(game._food, 'position', (1, 1)):
                with patch.object(game._collision, 'check_collision') as mock_collision:
                    mock_collision.return_value = {
                        "food": False,
                        "self": False,
                        "boundary": True
                    }
                    
                    # Act
                    game._update_game_state(10)
                    
                    # Assert
                    assert game._game_over is True


def test_game_reset():
    """Test that the Game class resets correctly."""
    # Arrange
    game = Game()
    
    # Modify game state
    game._score = 50
    game._game_over = True
    game._paused = True
    
    # Mock necessary components
    with patch.object(game._snake, 'reset') as mock_reset_snake:
        with patch.object(game._food, 'generate_food') as mock_generate_food:
            # Act
            game._reset_game()
            
            # Assert
            assert game._score == 0
            assert game._game_over is False
            assert game._paused is False
            mock_reset_snake.assert_called_once()
            mock_generate_food.assert_called_once()


def test_runtime_wiring():
    """Test basic runtime wiring by importing and instantiating core classes."""
    # This test ensures all modules can be imported and instantiated
    # without any import errors or circular dependencies
    
    # Act & Assert
    try:
        # Test importing all modules
        from python_snake_game import Game, Snake, Food, Collision
        from python_snake_game.game import Game as GameClass
        from python_snake_game.snake import Snake as SnakeClass
        from python_snake_game.food import Food as FoodClass
        from python_snake_game.collision import Collision as CollisionClass
        
        # Test instantiation
        game = Game()
        snake = Snake()
        food = Food()
        collision = Collision()
        
        # Verify they are the correct types
        assert isinstance(game, GameClass)
        assert isinstance(snake, SnakeClass)
        assert isinstance(food, FoodClass)
        assert isinstance(collision, CollisionClass)
        
    except Exception as e:
        pytest.fail(f"Runtime wiring test failed with error: {e}")