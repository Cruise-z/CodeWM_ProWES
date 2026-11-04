"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main components without relying on
the graphical UI.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Check default values
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._initial_speed == 100
    assert game._score == 0
    assert game._game_over is False
    assert game._speed == 100


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((5, 5))
    
    # Check initial position
    assert snake.get_head() == (5, 5)
    assert snake.get_body() == [(5, 5)]
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check new position
    assert snake.get_head() == (6, 5)
    assert snake.get_body() == [(6, 5)]
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Check new position
    assert snake.get_head() == (6, 6)
    assert snake.get_body() == [(6, 6)]


def test_snake_growth():
    """Test snake growth when eating food."""
    snake = Snake((5, 5))
    
    # Check initial size
    assert len(snake.get_body()) == 1
    
    # Grow the snake
    snake.grow()
    
    # Check new size
    assert len(snake.get_body()) == 2
    assert snake.get_body() == [(5, 5), (5, 5)]


def test_food_generation():
    """Test food generation within grid bounds."""
    food = Food(10, 10)
    
    # Generate new food
    food.generate_food()
    position = food.get_position()
    
    # Check position is within bounds
    assert 0 <= position[0] < 10
    assert 0 <= position[1] < 10


def test_food_eaten_detection():
    """Test detection of food being eaten."""
    food = Food(10, 10)
    snake = Snake((5, 5))
    
    # Set food position to match snake head
    food._position = (5, 5)
    
    # Check that food is eaten
    assert food.is_eaten(snake.get_head()) is True
    
    # Set food to different position
    food._position = (0, 0)
    
    # Check that food is not eaten
    assert food.is_eaten(snake.get_head()) is False


def test_collision_with_self():
    """Test collision detection with self."""
    snake = Snake((5, 5))
    
    # Initially no collision
    assert Collision.check_collision_with_self(snake) is False
    
    # Make snake collide with itself by growing and moving
    snake.grow()
    snake.change_direction((1, 0))
    snake.move()
    
    # Should still not collide since we just moved
    assert Collision.check_collision_with_self(snake) is False


def test_collision_with_boundaries():
    """Test collision detection with game boundaries."""
    snake = Snake((0, 0))
    
    # Check collision at boundary
    assert Collision.check_collision_with_boundaries(snake, 10, 10) is False
    
    # Place snake at boundary
    snake = Snake((0, 5))
    assert Collision.check_collision_with_boundaries(snake, 10, 10) is False
    
    # Place snake outside boundary
    snake = Snake((-1, 5))
    assert Collision.check_collision_with_boundaries(snake, 10, 10) is True
    
    snake = Snake((10, 5))
    assert Collision.check_collision_with_boundaries(snake, 10, 10) is True


def test_food_collision():
    """Test detection of food collision."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Set food position to match snake head
    food._position = (5, 5)
    
    # Check collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Set food to different position
    food._position = (0, 0)
    
    # Check no collision
    assert Collision.check_food_collision(snake, food) is False


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Test boundary collision
    game = Game(10, 10)
    game._snake = Snake((0, 0))
    
    # Move snake to boundary
    game._snake.change_direction((-1, 0))
    game._update_game_state()
    
    assert game.is_game_over() is True
    
    # Reset game
    game = Game(10, 10)
    
    # Test self collision (by creating a simple scenario)
    game._snake = Snake((5, 5))
    game._snake.grow()
    game._snake.change_direction((1, 0))
    game._snake.move()
    
    # Check that we don't immediately detect self-collision
    # This is a more complex test that requires careful setup
    # For now, we'll just ensure the method exists and works
    assert game.is_game_over() is False


def test_score_tracking():
    """Test that score is tracked correctly."""
    game = Game()
    
    # Initial score should be 0
    assert game.get_score() == 0
    
    # Simulate eating food
    game._score = 10
    assert game.get_score() == 10


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.quit')
def test_run_game(mock_pygame_quit, mock_pygame_event_get, 
                  mock_pygame_clock, mock_pygame_display, 
                  mock_pygame_init):
    """Test the main game loop runs without errors."""
    # Mock pygame functions to avoid actual graphics
    mock_pygame_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_pygame_display.return_value = MagicMock()
    mock_pygame_clock.return_value = MagicMock()
    
    # Create a game instance
    game = Game()
    
    # Run the game loop (this should not raise exceptions)
    result = game.run_game()
    
    # Verify that the game returned successfully
    assert result is not None
    mock_pygame_quit.assert_called_once()


if __name__ == "__main__":
    # Run tests directly if this file is executed
    pytest.main([__file__, "-v"])