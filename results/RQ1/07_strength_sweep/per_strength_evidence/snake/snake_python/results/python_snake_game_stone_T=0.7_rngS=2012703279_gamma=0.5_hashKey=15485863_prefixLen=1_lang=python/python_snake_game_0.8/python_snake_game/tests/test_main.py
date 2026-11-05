"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Any

# Import the modules that are part of the core domain logic
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(width=10, height=8, cell_size=20)
    
    assert game.score == 0
    assert game.game_over is False
    assert game._width == 10
    assert game._height == 8
    assert game._cell_size == 20


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake(initial_position=(5, 5))
    
    assert snake.head == (5, 5)
    assert snake.body == [(5, 5)]
    assert snake._direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(width=10, height=8, initial_position=(3, 4))
    
    assert food.position == (3, 4)
    assert food._width == 10
    assert food._height == 8


def test_collision_detection():
    """Test collision detection functionality."""
    # Create a snake and food for testing
    snake = Snake(initial_position=(5, 5))
    food = Food(width=10, height=10, initial_position=(7, 7))
    
    # Test snake-food collision (should be False initially)
    assert Collision.check_snake_food_collision(snake, food) is False
    
    # Make snake head match food position
    snake._body[0] = (7, 7)
    assert Collision.check_snake_food_collision(snake, food) is True


def test_snake_movement():
    """Test that the snake moves in the correct direction."""
    snake = Snake(initial_position=(5, 5))
    
    # Move right by default
    snake.move()
    assert snake.head == (6, 5)
    
    # Change direction and move
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (6, 4)
    
    # Change direction and move again
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (5, 4)


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake(initial_position=(5, 5))
    
    # Initially no growth pending
    assert snake._growth_pending == 0
    
    # Grow the snake
    snake.grow()
    assert snake._growth_pending == 1
    
    # Move once, should consume growth
    snake.move()
    assert snake._growth_pending == 0
    assert len(snake.body) == 2  # Should have grown by one segment


def test_food_generation():
    """Test that food generates at non-overlapping positions."""
    snake = Snake(initial_position=(5, 5))
    food = Food(width=10, height=10, initial_position=(3, 3))
    
    # Generate new food, ensuring it doesn't overlap with snake
    food.generate_food(snake.body)
    
    # Verify food position is not on snake body
    assert food.position not in snake.body


def test_boundary_collision():
    """Test boundary collision detection."""
    snake = Snake(initial_position=(0, 5))  # At left boundary
    
    # Check boundary collision - should be True when at edge
    assert Collision.check_snake_boundary_collision(snake, 10, 10) is True
    
    # Move snake inside bounds
    snake.change_direction("RIGHT")
    snake.move()
    assert Collision.check_snake_boundary_collision(snake, 10, 10) is False


def test_self_collision():
    """Test self collision detection."""
    snake = Snake(initial_position=(5, 5))
    
    # Grow snake and move to create self collision scenario
    snake.grow()
    snake.move()  # Head moves to (6, 5)
    snake.change_direction("UP")
    snake.move()  # Head moves to (6, 4)
    snake.change_direction("LEFT")
    snake.move()  # Head moves to (5, 4)
    snake.change_direction("DOWN")
    snake.move()  # Head moves to (5, 5) - this creates self collision
    
    # Check self collision
    assert Collision.check_snake_self_collision(snake) is True


def test_complete_game_flow():
    """Test a minimal complete game flow."""
    # Mock pygame to avoid actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Mock events to simulate key presses and quit
        mock_event_get.return_value = [
            MagicMock(type=pygame.KEYDOWN, key=pygame.K_RIGHT),
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create game instance
        game = Game(width=10, height=10, cell_size=20)
        
        # Mock the drawing and update methods to avoid rendering issues
        with patch.object(game, '_draw'), \
             patch.object(game, '_update_game_state'):
            
            # Run the game - this should not raise exceptions
            result = game.run_game()
            
            # Should return None on success
            assert result is None