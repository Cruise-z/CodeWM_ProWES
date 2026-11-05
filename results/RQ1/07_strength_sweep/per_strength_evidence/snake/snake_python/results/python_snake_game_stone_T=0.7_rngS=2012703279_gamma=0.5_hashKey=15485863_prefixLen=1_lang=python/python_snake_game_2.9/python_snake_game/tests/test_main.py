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
    """Test that Game initializes correctly with default values."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_game_run_game_method_exists():
    """Test that Game has the run_game method."""
    game = Game()
    
    # Should have the run_game method
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))


def test_snake_movement_and_growth():
    """Test basic snake movement and growth functionality."""
    # Create a simple snake at position (20, 20)
    snake = Snake((20, 20), 20)
    
    # Test initial state
    assert snake.head == (20, 20)
    assert len(snake.body) == 1
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Should have moved right by 20 pixels
    assert snake.head == (40, 20)
    
    # Grow snake
    snake.grow()
    
    # Should now have 2 segments
    assert len(snake.body) == 2
    assert snake.body[1] == (20, 20)  # Tail should be at original head position


def test_food_generation():
    """Test food generation works correctly."""
    food = Food(20)
    
    # Initially marked as eaten
    assert food.is_eaten() is True
    
    # Generate food
    food.generate_food(800, 600)
    
    # Should no longer be eaten
    assert food.is_eaten() is False
    
    # Position should be within valid range
    pos = food.position
    assert 0 <= pos[0] <= 780  # 800 - 20
    assert 0 <= pos[1] <= 580  # 600 - 20


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a snake and food
    snake = Snake((40, 40), 20)
    food = Food(20)
    food._position = (40, 40)  # Place food where snake head is
    
    # Test food collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Test boundary collision (snake head at boundary)
    snake_boundary = Snake((0, 0), 20)
    boundaries = (800, 600)
    
    assert Collision.check_boundary_collision(snake_boundary, boundaries) is False
    
    # Move snake outside boundary
    snake_boundary._body = [(800, 0)]  # Head at right edge
    assert Collision.check_boundary_collision(snake_boundary, boundaries) is True


def test_game_over_conditions():
    """Test that game properly detects game over conditions."""
    game = Game(800, 600, (400, 300), 20)
    
    # Test boundary collision
    game._snake._body = [(800, 300)]  # Head outside right boundary
    
    # Mock the collision check to return boundary collision
    with patch.object(Collision, 'check_collision') as mock_collision:
        mock_collision.return_value = "boundary"
        
        # Run the game (this will be mocked to prevent actual pygame calls)
        with patch('pygame.quit'):
            with patch('pygame.display.flip'):
                with patch('pygame.time.Clock'):
                    with patch('pygame.event.get') as mock_events:
                        # Simulate quit event
                        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
                        
                        # Call run_game and expect it to return game over message
                        result = game.run_game()
                        assert "Game Over!" in result
                        assert game.game_over is True