"""
Automated test suite for the Python Snake Game.

This module contains tests for the core game functionality,
focusing on runtime wiring and basic core rules.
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
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake((5, 5))
    
    # Initial position should be at (5, 5)
    assert snake.get_position() == (5, 5)
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    
    # Should be at (6, 5)
    assert snake.get_position() == (6, 5)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    
    # Should be at (6, 6)
    assert snake.get_position() == (6, 6)


def test_snake_growth():
    """Test that the snake grows when eating food."""
    snake = Snake((5, 5))
    
    # Initial segments count
    initial_segments = len(snake.get_segments())
    assert initial_segments == 1
    
    # Grow the snake
    snake.grow()
    
    # Should have one more segment
    new_segments = len(snake.get_segments())
    assert new_segments == 2


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(10, 10)
    
    position = food.get_position()
    
    # Position should be within grid bounds
    assert 0 <= position[0] < 10
    assert 0 <= position[1] < 10


def test_collision_detection():
    """Test collision detection between snake and food."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Set food position to match snake head
    food._position = (5, 5)
    
    collision = Collision(10, 10)
    
    # Should detect collision
    assert collision.check_collision(snake, food) is True
    
    # Move food away
    food._position = (0, 0)
    
    # Should not detect collision
    assert collision.check_collision(snake, food) is False


def test_wall_collision():
    """Test wall collision detection."""
    collision = Collision(10, 10)
    snake = Snake((0, 5))  # At the left edge
    
    # Should detect collision when head goes out of bounds
    snake.change_direction((-1, 0))  # Moving left
    snake.move()
    
    assert collision.check_wall_collision(snake) is True
    
    # Reset and test upper boundary
    snake = Snake((5, 0))
    snake.change_direction((0, -1))  # Moving up
    snake.move()
    
    assert collision.check_wall_collision(snake) is True


def test_self_collision():
    """Test self-collision detection."""
    snake = Snake((5, 5))
    snake.change_direction((1, 0))
    snake.move()
    snake.change_direction((0, 1))
    snake.move()
    
    # This should not cause self collision yet
    collision = Collision(10, 10)
    assert collision.check_self_collision(snake) is False
    
    # Create a situation where snake head would collide with body
    snake.change_direction((-1, 0))  # Move back towards itself
    snake.move()
    
    # This should cause self collision now
    assert collision.check_self_collision(snake) is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    collision = Collision(10, 10)
    snake = Snake((0, 5))  # At the left edge
    
    # Wall collision should trigger game over
    snake.change_direction((-1, 0))  # Moving left
    snake.move()
    
    assert collision.check_game_over(snake) is True
    
    # Reset and test self collision
    snake = Snake((5, 5))
    snake.change_direction((1, 0))
    snake.move()
    snake.change_direction((0, 1))
    snake.move()
    snake.change_direction((-1, 0))
    snake.move()
    
    assert collision.check_game_over(snake) is True


def test_update_game_state_no_collision():
    """Test game state update with no collisions."""
    game = Game()
    
    initial_score = game._score
    initial_segments = len(game._snake.get_segments())
    
    # Simulate a normal game tick
    game._update_game_state()
    
    # Score should remain unchanged
    assert game._score == initial_score
    
    # Snake should have moved (one more segment due to default behavior)
    # Actually, since no food is eaten, snake shouldn't grow
    assert len(game._snake.get_segments()) == initial_segments


def test_update_game_state_food_collision():
    """Test game state update when food is eaten."""
    game = Game()
    
    # Place food where snake head currently is
    game._food._position = game._snake.get_position()
    
    initial_score = game._score
    initial_segments = len(game._snake.get_segments())
    
    # Simulate eating food
    game._update_game_state()
    
    # Score should increase by 10
    assert game._score == initial_score + 10
    
    # Snake should have grown
    assert len(game._snake.get_segments()) == initial_segments + 1


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.quit')
def test_run_game(mock_quit, mock_flip, mock_event_get, mock_clock, mock_set_mode, mock_init):
    """Test the main game loop runs without errors."""
    # Setup mocks
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_clock.return_value.tick.return_value = None
    
    game = Game()
    
    # This should not raise any exceptions
    result = game.run_game()
    
    # Verify that pygame was initialized and quit
    mock_init.assert_called_once()
    mock_quit.assert_called_once()
    
    # Result should be a string indicating game over
    assert isinstance(result, str)
    assert "Game Over!" in result