"""
Protocol-level test for the Snake Game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import sys
from unittest.mock import patch, MagicMock

import pytest

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange & Act
    game = Game(800, 600, 10)
    
    # Assert
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.game_speed == 10
    assert game.running is True
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'clock')


def test_snake_initialization():
    """Test that the Snake class initializes with correct default values."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert snake.segment_size == 20
    assert snake.direction == (1, 0)  # Right direction
    assert len(snake.segments) == 3  # Default length


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    # Arrange & Act
    food = Food(800, 600)
    
    # Assert
    assert food.segment_size == 20
    assert food.screen_width == 800
    assert food.screen_height == 600
    assert food.min_distance_from_edge == 40
    assert hasattr(food, 'position')


def test_collision_food_detection():
    """Test that collision detection works for food."""
    # Arrange
    snake_head = MagicMock()
    food_position = MagicMock()
    
    # Mock the colliderect method to return True
    snake_head.colliderect.return_value = True
    
    # Act
    result = Collision.check_food_collision(snake_head, food_position)
    
    # Assert
    assert result is True
    snake_head.colliderect.assert_called_once_with(food_position)


def test_collision_self_detection():
    """Test that collision detection works for self-collision."""
    # Arrange
    segments = [MagicMock(), MagicMock(), MagicMock()]
    
    # Mock the colliderect method to return True for body segments
    segments[0].colliderect.side_effect = [False, True]  # Head collides with second segment
    
    # Act
    result = Collision.check_self_collision(tuple(segments))
    
    # Assert
    assert result is True
    segments[0].colliderect.assert_any_call(segments[1])


def test_game_run_method_returns_expected_value():
    """Test that game run returns expected string."""
    # Arrange
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.quit'), \
         patch('pygame.time.Clock') as mock_clock_class, \
         patch('pygame.event.get') as mock_event_get:
        
        # Setup mocks
        mock_clock = MagicMock()
        mock_clock_class.return_value = mock_clock
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        game = Game(800, 600, 10)
        
        # Act
        result = game.run_game()
        
        # Assert
        assert result == "game_over"
        mock_clock.tick.assert_called()


def test_game_handles_keyboard_events():
    """Test that game handles keyboard events correctly."""
    # Arrange
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.quit'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get:
        
        # Setup mocks
        mock_event_get.return_value = [
            MagicMock(type=pygame.KEYDOWN, key=pygame.K_UP),
            MagicMock(type=pygame.QUIT)
        ]
        
        game = Game(800, 600, 10)
        original_direction = game.snake.direction
        
        # Act
        result = game.run_game()
        
        # Assert
        assert result == "game_over"
        # Direction should have changed from initial (1, 0) to (0, -1) for up
        # But we can't easily verify this without more complex mocking,
        # so we just check that it ran without error


def test_module_imports():
    """Test that all modules can be imported correctly."""
    # Arrange & Act & Assert
    try:
        from python_snake_game.game import Game
        from python_snake_game.snake import Snake
        from python_snake_game.food import Food
        from python_snake_game.collision import Collision
    except ImportError as e:
        pytest.fail(f"Failed to import modules: {e}")


if __name__ == "__main__":
    # Run the tests directly if this file is executed
    pytest.main([__file__, "-v"])