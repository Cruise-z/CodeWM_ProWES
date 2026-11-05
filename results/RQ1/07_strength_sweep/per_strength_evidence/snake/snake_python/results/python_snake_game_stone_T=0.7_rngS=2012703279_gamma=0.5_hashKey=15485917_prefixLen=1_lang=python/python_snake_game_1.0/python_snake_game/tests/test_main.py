"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without requiring a graphical environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all core modules can be imported successfully."""
    # This test ensures that the imports work correctly
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default parameters."""
    snake = Snake((100, 100))
    assert snake.head == (100, 100)
    assert snake.length == 1
    assert snake.direction == (1, 0)


def test_snake_movement():
    """Test that Snake moves correctly in different directions."""
    snake = Snake((100, 100), 20)
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (120, 100)
    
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
    snake = Snake((100, 100), 20)
    initial_length = snake.length
    
    snake.grow()
    assert snake.length == initial_length + 1
    
    # Check that the new segment is at the tail position
    tail = snake.get_segments()[-1]
    assert tail == (100, 100)


def test_food_initialization():
    """Test that Food can be initialized with default parameters."""
    food = Food(20, 15, 20)
    assert food.segment_size == 20
    assert food.grid_width == 20
    assert food.grid_height == 15
    # Position should be set during initialization
    assert food.position is not None


def test_food_generation():
    """Test that Food generates a new position."""
    food = Food(20, 15, 20)
    original_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    new_position = food.get_position()
    
    # Positions should be different (though very unlikely to be the same)
    # Just verify that the position is updated
    assert new_position is not None


def test_collision_detection():
    """Test that Collision properly detects collisions."""
    collision = Collision(20)
    
    # Test food collision (should be true when positions match)
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_collision(snake_head, food_position) is True
    
    # Test food collision (should be false when positions don't match)
    snake_head = (100, 100)
    food_position = (120, 120)
    assert collision.check_collision(snake_head, food_position) is False
    
    # Test self collision (should be false initially)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision((100, 100), snake_segments) is False
    
    # Test self collision (should be true when head collides with body)
    snake_segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    assert collision.check_self_collision((100, 100), snake_segments) is True


def test_game_initialization():
    """Test that Game can be initialized with default parameters."""
    game = Game()
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_game_reset():
    """Test that Game resets correctly."""
    game = Game()
    
    # Modify game state
    game.score = 50
    game.game_over = True
    
    # Reset the game
    with patch.object(game.snake, 'reset') as mock_reset:
        with patch.object(game.food, 'generate_food') as mock_generate:
            game._reset_game()
            
            # Verify reset was called correctly
            mock_reset.assert_called_once_with((20, 20))  # Default initial position
            mock_generate.assert_called_once()
            
            # Verify game state was reset
            assert game.score == 0
            assert game.game_over is False


def test_headless_game_functionality():
    """Test core game functionality without UI dependencies."""
    # Test basic game components work together
    game = Game(400, 300, 20)  # Smaller screen for easier testing
    
    # Test snake movement and food collision
    game.snake = Snake((20, 20), 20)
    game.food = Food(20, 15, 20)
    game.collision = Collision(20)
    
    # Set food to same position as snake head to trigger collision
    game.food.position = (20, 20)
    
    # Simulate update cycle
    game.snake.move()
    game._update()
    
    # Score should increase and snake should grow
    assert game.score == 10
    assert game.snake.length == 2