"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game mechanics as specified in the design requirements.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game.snake is not None
    assert game.food is not None
    assert game.snake.segments is not None
    assert game.food.position is not None


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)
    segment_size = 20
    
    snake = Snake(initial_position, initial_direction, segment_size)
    
    # Act
    snake.move()
    
    # Assert
    expected_head = (120, 100)  # Should move right by segment_size
    assert snake.head == expected_head
    assert len(snake.segments) == 1  # Should still have only one segment


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)
    segment_size = 20
    
    snake = Snake(initial_position, initial_direction, segment_size)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == 2  # Should now have two segments
    assert snake.segments[1] == initial_position  # New segment should be at old head position


def test_food_generation():
    """Test that food generates at a valid position."""
    # Arrange
    segment_size = 20
    screen_width = 800
    screen_height = 600
    
    food = Food(segment_size, screen_width, screen_height)
    
    # Act
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Assert
    assert old_position != new_position  # Position should change
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert new_position[0] % segment_size == 0  # Should align to grid
    assert new_position[1] % segment_size == 0  # Should align to grid


def test_collision_detection():
    """Test that collision detection works for food."""
    # Arrange
    snake = Snake((100, 100), (1, 0), 20)
    food = Food(20, 800, 600)
    # Place food at snake head position
    food._position = (100, 100)
    
    # Act
    collision_result = Collision.check_collision(snake, food)
    
    # Assert
    assert collision_result is True


def test_wall_collision():
    """Test that wall collision is detected correctly."""
    # Arrange
    snake = Snake((0, 100), (-1, 0), 20)  # Head at left edge
    screen_width = 800
    screen_height = 600
    
    # Act
    collision_result = Collision.check_wall_collision(snake, screen_width, screen_height)
    
    # Assert
    assert collision_result is True


def test_self_collision():
    """Test that self collision is detected correctly."""
    # Arrange
    # Create a snake with head at (100, 100) and body at (120, 100)
    snake = Snake((100, 100), (1, 0), 20)
    snake.grow()  # Now snake has two segments
    # Move snake so head goes to body position
    snake.move()
    snake.move()  # Now head at (120, 100) which is where body was
    
    # Act
    collision_result = Collision.check_self_collision(snake)
    
    # Assert
    assert collision_result is True


def test_game_run_method():
    """Test that game run method returns appropriate values."""
    # Arrange
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'), \
         patch('pygame.display.get_surface') as mock_surface:
        
        # Mock the surface to return a mock object
        mock_surface_obj = MagicMock()
        mock_surface.return_value = mock_surface_obj
        
        # Mock events to simulate quitting
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Mock clock.tick to avoid delays
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        game = Game(800, 600, 20)
        
        # Act
        result = game.run_game()
        
        # Assert
        assert result == "quit"


if __name__ == "__main__":
    pytest.main([__file__])