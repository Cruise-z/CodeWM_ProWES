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
    game = Game()
    
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._game_over is False
    assert game._score == 0
    
    # Verify that game objects are properly created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((10, 10), (1, 0))  # Start at (10,10) moving right
    
    # Initial state
    assert snake.head == (10, 10)
    assert snake.body == [(10, 10)]
    
    # Move snake
    snake.move()
    
    # After one move, head should be at (11, 10)
    assert snake.head == (11, 10)
    assert snake.body == [(11, 10)]


def test_snake_growth():
    """Test that snake grows when instructed."""
    snake = Snake((10, 10), (1, 0))
    
    # Initial state
    assert snake.head == (10, 10)
    assert len(snake.body) == 1
    
    # Grow snake
    snake.grow()
    
    # Move snake after growth
    snake.move()
    
    # Should have grown by one segment
    assert len(snake.body) == 2
    assert snake.head == (11, 10)


def test_food_generation():
    """Test that food can be generated at valid positions."""
    food = Food(20, 15)
    snake = Snake((10, 10))
    
    # Generate food
    food.generate_food(snake.body)
    
    # Check that food was generated
    assert food.generated is True
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] >= 0 and food.position[0] < 20
    assert food.position[1] >= 0 and food.position[1] < 15


def test_collision_detection_boundary():
    """Test that collision is detected when snake hits boundary."""
    collision = Collision(20, 15)
    snake = Snake((0, 0), (-1, 0))  # Moving left from edge
    food = Food(20, 15)
    
    # Move snake to hit left boundary
    snake.move()
    
    # Should detect collision with boundary
    assert collision.check_collision(snake, food) is True


def test_collision_detection_self():
    """Test that collision is detected when snake hits itself."""
    collision = Collision(20, 15)
    snake = Snake((10, 10))
    
    # Make snake grow and turn back on itself
    snake.grow()
    snake.change_direction((0, 1))
    snake.move()
    snake.change_direction((1, 0))
    snake.move()
    
    # Snake should collide with itself
    assert collision.check_collision(snake, Food(20, 15)) is True


def test_food_collision_detection():
    """Test that snake can detect when it eats food."""
    collision = Collision(20, 15)
    snake = Snake((10, 10))
    food = Food(20, 15)
    
    # Position food directly in front of snake
    food._position = (11, 10)
    food._generated = True
    
    # Snake should eat the food
    assert collision.check_food_collision(snake, food) is True


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
def test_game_run(mock_event_get, mock_clock, mock_flip, mock_display, mock_init):
    """Test that the game can run without errors."""
    # Mock pygame functions to prevent actual rendering
    mock_display.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    game = Game()
    
    # This should not raise any exceptions
    result = game.run_game()
    
    assert result in ["quit", "game_over"]