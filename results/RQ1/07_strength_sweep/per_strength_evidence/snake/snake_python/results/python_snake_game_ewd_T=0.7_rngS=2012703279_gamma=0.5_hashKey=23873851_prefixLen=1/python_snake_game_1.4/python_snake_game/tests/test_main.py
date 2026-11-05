"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It focuses on testing the integration between the main components without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that Game initializes correctly with default values."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._initial_speed == 100
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_game_run_game_returns_success():
    """Test that run_game method returns 'success' when game completes normally."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.time.get_ticks') as mock_get_ticks, \
         patch('pygame.quit'):
        
        # Setup mocks for game loop
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        mock_get_ticks.side_effect = [0, 1000]  # First call returns 0, second returns 1000
        
        game = Game()
        result = game.run_game()
        
        assert result == "success"


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake with known initial position
    initial_segments = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_segments)
    
    # Verify initial state
    assert snake.segments == initial_segments
    assert snake.head == (5, 5)
    
    # Move the snake
    snake.move()
    
    # Check that head moved right and tail was removed
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 5)


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Verify initial state
    assert len(snake.segments) == 3
    
    # Grow the snake
    snake.grow()
    
    # Check that a new segment was added at the tail
    expected_segments = [(5, 5), (4, 5), (3, 5), (3, 5)]
    assert snake.segments == expected_segments


def test_food_generation():
    """Test food generation with fixed seed for reproducibility."""
    food = Food(10, 10, seed=42)
    
    # Verify initial position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Position should change
    assert food.position != old_position


def test_collision_detection_wall():
    """Test wall collision detection."""
    # Create a snake at the edge of the grid
    snake = Snake([(0, 5)])  # Head at left edge
    food = Food(10, 10)
    
    collision_result = Collision.check_collision(snake, food, 10, 10)
    
    assert collision_result["collided"] is True
    assert collision_result["type"] == "wall"


def test_collision_detection_self():
    """Test self-collision detection."""
    # Create a snake that will collide with itself
    snake = Snake([(5, 5), (4, 5), (3, 5), (4, 5)])  # Head collides with segment
    food = Food(10, 10)
    
    collision_result = Collision.check_collision(snake, food, 10, 10)
    
    assert collision_result["collided"] is True
    assert collision_result["type"] == "self"


def test_collision_detection_food():
    """Test food collision detection."""
    # Create a snake whose head is at food position
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head position
    
    collision_result = Collision.check_collision(snake, food, 10, 10)
    
    assert collision_result["collided"] is True
    assert collision_result["type"] == "food"


def test_collision_detection_no_collision():
    """Test no collision detection."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    food = Food(10, 10)
    food._position = (9, 9)  # Place food away from snake
    
    collision_result = Collision.check_collision(snake, food, 10, 10)
    
    assert collision_result["collided"] is False
    assert collision_result["type"] == "none"


if __name__ == "__main__":
    pytest.main([__file__])