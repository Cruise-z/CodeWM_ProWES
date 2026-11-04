"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation.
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
    """Test that the Game class can be initialized correctly."""
    game = Game(20, 15)
    
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert game._running is False
    assert game._score == 0
    assert game._game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake((10, 10))
    
    assert snake.head == (10, 10)
    assert snake.body == [(10, 10)]
    assert snake.get_direction() == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(20, 15, (5, 5))
    
    assert food._grid_width == 20
    assert food._grid_height == 15
    assert food.position == (5, 5)


def test_collision_detection():
    """Test the collision detection functionality."""
    # Create a snake at position (10, 10)
    snake = Snake((10, 10))
    
    # Create food at the same position
    food = Food(20, 15, (10, 10))
    
    # Check food collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Create food at different position
    food2 = Food(20, 15, (15, 15))
    
    # Check food collision
    assert Collision.check_food_collision(snake, food2) is False
    
    # Check self collision (no collision initially)
    assert Collision.check_self_collision(snake) is False
    
    # Create a snake that collides with itself
    snake_self_collision = Snake((10, 10))
    snake_self_collision._body = [(10, 10), (11, 10), (10, 10)]  # Head collides with body
    
    assert Collision.check_self_collision(snake_self_collision) is True


def test_boundary_collision():
    """Test boundary collision detection."""
    snake = Snake((10, 10))
    
    # Test normal position (no collision)
    assert Collision.check_boundary_collision(snake, 20, 15) is False
    
    # Test collision with left boundary
    snake_left = Snake((-1, 10))
    assert Collision.check_boundary_collision(snake_left, 20, 15) is True
    
    # Test collision with top boundary
    snake_top = Snake((10, -1))
    assert Collision.check_boundary_collision(snake_top, 20, 15) is True
    
    # Test collision with right boundary
    snake_right = Snake((20, 10))
    assert Collision.check_boundary_collision(snake_right, 20, 15) is True
    
    # Test collision with bottom boundary
    snake_bottom = Snake((10, 15))
    assert Collision.check_boundary_collision(snake_bottom, 20, 15) is True


def test_snake_movement():
    """Test snake movement functionality."""
    snake = Snake((10, 10))
    
    # Test initial state
    assert snake.head == (10, 10)
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    assert snake.head == (11, 10)
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    
    assert snake.head == (11, 11)
    
    # Move snake left
    snake.change_direction((-1, 0))
    snake.move()
    
    assert snake.head == (10, 11)
    
    # Move snake up
    snake.change_direction((0, -1))
    snake.move()
    
    assert snake.head == (10, 10)


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake((10, 10))
    
    # Test initial state
    assert len(snake.body) == 1
    
    # Grow snake
    snake.grow()
    
    assert len(snake.body) == 2
    assert snake.body[-1] == (10, 10)  # Tail should be at original head position


def test_food_generation():
    """Test food generation functionality."""
    food = Food(20, 15, (5, 5))
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should have changed
    assert food.position != initial_position
    
    # Position should be within grid bounds
    x, y = food.position
    assert 0 <= x < 20
    assert 0 <= y < 15


def test_main_function_runtime_wiring():
    """Test that the main function can be called without errors."""
    # Mock pygame.init to avoid actual initialization during test
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.quit') as mock_quit, \
         patch('pygame.event.get', return_value=[MagicMock(type=pygame.QUIT)]):
        
        # Mock the necessary pygame functions
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        
        # Call the main function
        from Main import main
        result = main()
        
        # Verify the result
        assert result == "success"
        
        # Verify pygame was initialized
        mock_init.assert_called_once()
        mock_quit.assert_called_once()


if __name__ == "__main__":
    # Run the tests if this file is executed directly
    pytest.main([__file__, "-v"])