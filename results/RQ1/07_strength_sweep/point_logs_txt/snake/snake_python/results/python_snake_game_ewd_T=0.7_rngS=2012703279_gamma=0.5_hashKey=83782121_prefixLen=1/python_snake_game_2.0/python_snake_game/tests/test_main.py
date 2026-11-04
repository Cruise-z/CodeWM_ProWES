"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It focuses on ensuring the game
can be instantiated and runs without errors, and tests a fundamental
gameplay rule - snake growth when eating food.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_growth_when_eating_food():
    """Test that snake grows when it eats food (core gameplay rule)."""
    # Arrange
    game = Game()
    
    # Mock the food position to be exactly where snake head is
    # This simulates the snake eating the food
    initial_snake_segments = game._snake.get_segments()
    food_position = initial_snake_segments[0]  # Food at snake head position
    
    # Mock the food to return our predetermined position
    with patch.object(game._food, 'get_position', return_value=food_position):
        with patch.object(game._collision, 'check_collision_with_food', return_value=True):
            initial_length = len(initial_snake_segments)
            
            # Act - update game state (this should trigger snake growth)
            game._update_game_state()
            
            # Assert
            final_snake_segments = game._snake.get_segments()
            final_length = len(final_snake_segments)
            
            # Snake should have grown by one segment
            assert final_length == initial_length + 1


def test_game_over_condition_wall_collision():
    """Test that game ends when snake hits the wall."""
    # Arrange
    game = Game()
    
    # Move snake to hit the wall (outside grid boundary)
    # Assuming grid size is (20, 20), position (20, 10) would be out of bounds
    with patch.object(game._snake, 'get_head', return_value=(20, 10)):
        with patch.object(game._collision, 'check_collision_with_walls', return_value=True):
            # Act
            game._update_game_state()
            
            # Assert
            assert game._game_over is True


def test_game_over_condition_self_collision():
    """Test that game ends when snake collides with itself."""
    # Arrange
    game = Game()
    
    # Mock snake to have self-collision
    with patch.object(game._collision, 'check_collision_with_self', return_value=True):
        # Act
        game._update_game_state()
        
        # Assert
        assert game._game_over is True


def test_basic_runtime_wiring():
    """Test basic runtime wiring - importing and running the main components."""
    # Arrange
    from python_snake_game import Game, Snake, Food, Collision
    
    # Act
    game_class = Game
    snake_class = Snake
    food_class = Food
    collision_class = Collision
    
    # Assert
    assert game_class is not None
    assert snake_class is not None
    assert food_class is not None
    assert collision_class is not None
    
    # Test instantiation
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None