"""
Automated tests for the Python Snake Game.

This module contains tests for the core game functionality,
focusing on runtime wiring and basic game rules.
"""

import pytest
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False


def test_game_reset():
    """Test that the game resets properly."""
    game = Game()
    
    # Modify game state
    game._game_over = True
    game._snake._body = [(5, 5)]
    
    # Reset the game
    game._reset_game()
    
    # Verify reset state
    assert game._game_over is False
    assert game._snake.body == [(10, 10)]  # Default initial position
    assert game._food.is_eaten is True


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((10, 10))
    
    # Test initial state
    assert snake.head == (10, 10)
    assert snake.body == [(10, 10)]
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    
    assert snake.head == (11, 10)
    assert snake.body == [(11, 10)]
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    
    assert snake.head == (11, 11)
    assert snake.body == [(11, 11), (11, 10)]


def test_snake_growth():
    """Test snake growth when eating food."""
    snake = Snake((10, 10))
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # Should have grown by one segment
    assert len(snake.body) == 2
    assert snake.body == [(11, 10), (10, 10)]
    
    # Grow again
    snake.grow()
    snake.move()
    
    # Should have grown again
    assert len(snake.body) == 3
    assert snake.body == [(12, 10), (11, 10), (10, 10)]


def test_food_generation():
    """Test food generation logic."""
    food = Food(20, 15)
    snake = Snake((10, 10))
    
    # Generate food initially
    food.generate_food(snake.body)
    
    assert food.is_eaten is False
    assert food.position != (10, 10)  # Should not overlap with snake
    
    # Consume food
    food.consume()
    assert food.is_eaten is True
    
    # Generate new food
    food.generate_food(snake.body)
    assert food.is_eaten is False


def test_collision_detection_with_self():
    """Test collision detection with self."""
    snake = Snake((10, 10))
    
    # No collision initially
    collision = Collision()
    assert collision.check_collision_with_self(snake) is False
    
    # Create a self-collision scenario
    snake._body = [(10, 10), (11, 10), (10, 10)]  # Head collides with itself
    assert collision.check_collision_with_self(snake) is True


def test_collision_detection_with_boundaries():
    """Test collision detection with game boundaries."""
    collision = Collision(20, 15)
    snake = Snake((10, 10))
    
    # No collision initially
    assert collision.check_collision_with_boundaries(snake) is False
    
    # Move snake outside boundaries
    snake._body = [(-1, 10)]  # Head outside left boundary
    assert collision.check_collision_with_boundaries(snake) is True
    
    # Reset and test other boundaries
    snake._body = [(20, 10)]  # Head outside right boundary
    assert collision.check_collision_with_boundaries(snake) is True
    
    snake._body = [(10, -1)]  # Head outside top boundary
    assert collision.check_collision_with_boundaries(snake) is True
    
    snake._body = [(10, 15)]  # Head outside bottom boundary
    assert collision.check_collision_with_boundaries(snake) is True


def test_food_consumption():
    """Test food consumption logic."""
    collision = Collision(20, 15)
    snake = Snake((10, 10))
    food = Food(20, 15)
    
    # Place food at snake's head position
    food._position = (10, 10)
    food._is_eaten = False
    
    # Check consumption
    assert collision.check_food_consumption(snake, food) is True
    
    # Consume food
    food.consume()
    assert collision.check_food_consumption(snake, food) is False


def test_game_run_game_basic():
    """Test basic game execution without actual pygame rendering."""
    with patch('pygame.display.update') as mock_update, \
         patch('pygame.time.Clock') as mock_clock_class:
        
        # Mock the clock
        mock_clock = MagicMock()
        mock_clock_class.return_value = mock_clock
        
        # Create a simple game
        game = Game()
        
        # Mock the game loop to run only once
        with patch.object(game, '_reset_game') as mock_reset:
            # Call run_game once
            result = game.run_game()
            
            # Verify that reset was called
            mock_reset.assert_called_once()
            
            # Since no actual game over condition is met in this test,
            # the result should be None (success)
            assert result is None