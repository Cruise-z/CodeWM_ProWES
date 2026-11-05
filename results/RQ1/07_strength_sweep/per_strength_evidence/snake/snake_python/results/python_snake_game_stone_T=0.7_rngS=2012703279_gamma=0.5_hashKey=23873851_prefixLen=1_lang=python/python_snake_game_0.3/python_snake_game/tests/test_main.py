"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game logic without UI dependencies.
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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.cell_size == 30
    assert game.score == 0
    assert game.game_over is False
    assert game.paused is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_initialization():
    """Test that the Snake class can be initialized with a given body."""
    initial_body = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_body)
    
    assert snake.get_body() == initial_body
    assert snake.get_head() == (5, 5)
    assert snake.get_length() == 3


def test_food_initialization():
    """Test that the Food class can be initialized and generates a position."""
    food = Food(10, 10)
    
    # Check that food has been generated
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Create a simple scenario with no collisions
    snake_body = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(snake_body)
    food = Food(10, 10)
    # Place food away from snake
    food._position = (9, 9)
    
    result = Collision.check_collision(snake, food, 10, 10)
    
    assert result["collided"] is False
    assert result["type"] == "none"


def test_collision_detection_wall_collision():
    """Test collision detection when snake hits the wall."""
    # Create a snake at the edge of the grid
    snake_body = [(0, 5)]  # Snake head at left edge
    snake = Snake(snake_body)
    food = Food(10, 10)
    
    result = Collision.check_collision(snake, food, 10, 10)
    
    assert result["collided"] is True
    assert result["type"] == "wall"


def test_collision_detection_self_collision():
    """Test collision detection when snake collides with itself."""
    # Create a snake that will collide with itself
    snake_body = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (0, 5), (0, 4), (0, 3), (0, 2), (0, 1), (0, 0)]
    snake = Snake(snake_body)
    # Move snake to make it collide with itself
    snake.change_direction((1, 0))  # Move right
    snake.move()  # This should cause self collision
    
    result = Collision.check_collision(snake, Food(10, 10), 10, 10)
    
    assert result["collided"] is True
    assert result["type"] == "self"


def test_collision_detection_food_collision():
    """Test collision detection when snake eats food."""
    # Create a snake whose head is at the food position
    snake_body = [(5, 5)]
    snake = Snake(snake_body)
    food = Food(10, 10)
    # Position food at snake head
    food._position = (5, 5)
    
    result = Collision.check_collision(snake, food, 10, 10)
    
    assert result["collided"] is True
    assert result["type"] == "food"


def test_snake_movement():
    """Test that snake moves correctly."""
    initial_body = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_body)
    
    # Store initial head position
    initial_head = snake.get_head()
    
    # Move snake
    snake.move()
    
    # Check that head moved one step right (default direction)
    expected_head = (initial_head[0] + 1, initial_head[1])
    assert snake.get_head() == expected_head
    
    # Check that body shifted correctly
    body = snake.get_body()
    assert len(body) == 3  # Length should remain the same
    assert body[0] == expected_head  # New head
    assert body[1] == initial_head  # Old head becomes second segment


def test_snake_growth():
    """Test that snake grows when instructed."""
    initial_body = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_body)
    
    initial_length = snake.get_length()
    
    # Grow snake
    snake.grow()
    
    # Check that length increased by one
    assert snake.get_length() == initial_length + 1
    
    # Check that new segment was added at tail
    body = snake.get_body()
    assert len(body) == initial_length + 1
    assert body[-1] == (3, 5)  # Tail should be at original tail position


def test_food_generation():
    """Test that food generates a new position."""
    food = Food(10, 10)
    
    # Store initial position
    initial_pos = food.get_position()
    
    # Generate new food position
    food.generate_food()
    
    # Check that position changed
    new_pos = food.get_position()
    assert new_pos != initial_pos
    
    # Check that new position is within bounds
    assert 0 <= new_pos[0] < 10
    assert 0 <= new_pos[1] < 10


def test_game_run_without_pygame():
    """Test that the game can be instantiated and methods called without pygame."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock'), \
         patch('pygame.quit'):
        
        # Mock event handling to simulate a quick game run
        with patch('pygame.event.get') as mock_event_get:
            # Simulate a few events including quit
            mock_events = [MagicMock(type=pygame.QUIT)]
            mock_event_get.return_value = mock_events
            
            # Create and run game
            game = Game()
            
            # Call run_game but expect it to return early due to mocked events
            result = game.run_game()
            
            # Should return None since it didn't actually run a full game
            assert result is None