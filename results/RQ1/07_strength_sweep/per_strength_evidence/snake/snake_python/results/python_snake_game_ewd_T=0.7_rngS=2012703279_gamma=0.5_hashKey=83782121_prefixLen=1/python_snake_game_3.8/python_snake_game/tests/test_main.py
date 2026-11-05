"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as specified in the project requirements.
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
    
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_running')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake class initializes with correct default values."""
    snake = Snake()
    
    assert snake is not None
    assert snake.head == (100, 100)
    assert snake.segments == [(100, 100)]
    assert snake._direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class initializes with correct default values."""
    food = Food()
    
    assert food is not None
    assert food._grid_width == 50
    assert food._grid_height == 50
    assert food._is_eaten is True


def test_collision_initialization():
    """Test that the Collision class initializes with correct default values."""
    collision = Collision()
    
    assert collision is not None
    assert collision._grid_width == 50
    assert collision._grid_height == 50


def test_snake_movement():
    """Test that the snake moves correctly in the default direction."""
    snake = Snake()
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that head position changed
    assert snake.head != initial_head
    
    # Check that direction remains the same
    assert snake._direction == "RIGHT"


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake()
    
    # Store initial segments count
    initial_segments = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Move to trigger growth
    snake.move()
    
    # Check that snake grew
    assert len(snake.segments) == initial_segments + 1


def test_food_generation():
    """Test that food can be generated at a valid position."""
    snake = Snake()
    food = Food()
    
    # Generate food for the first time
    food.generate_food(snake.segments)
    
    # Check that food was generated
    assert not food.is_eaten
    assert food.position is not None


def test_collision_detection_no_collision():
    """Test that collision detection returns NONE when no collision occurs."""
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Generate food so that it doesn't collide with snake initially
    food.generate_food(snake.segments)
    
    # Check collision status
    collision_result = collision.check_collision(snake, food)
    
    # Should return NONE when no collision
    assert collision_result == "NONE"


def test_game_score_property():
    """Test that the game score property works correctly."""
    game = Game()
    
    # Initially score should be 0
    assert game.score == 0
    
    # Simulate scoring
    game._score = 10
    
    # Check score property
    assert game.score == 10


def test_game_over_property():
    """Test that the game over property works correctly."""
    game = Game()
    
    # Initially game should not be over
    assert not game.is_game_over
    
    # Set game over flag
    game._game_over = True
    
    # Check game over property
    assert game.is_game_over


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
@patch('pygame.quit')
def test_game_run_game(mock_pygame_quit, mock_clock, mock_flip, mock_set_mode, mock_pygame_init):
    """Test that run_game method executes without errors."""
    # Mock pygame functions to avoid actual display creation
    mock_set_mode.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    
    # Create game instance
    game = Game()
    
    # Mock pygame event handling to exit immediately
    with patch('pygame.event.get') as mock_events:
        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Call run_game - should not raise exception
        result = game.run_game()
        
        # Verify expected return value
        assert result in ["GAME_OVER", "EXITED"]
        
        # Verify pygame functions were called
        mock_pygame_init.assert_called_once()
        mock_set_mode.assert_called_once()
        mock_pygame_quit.assert_called_once()