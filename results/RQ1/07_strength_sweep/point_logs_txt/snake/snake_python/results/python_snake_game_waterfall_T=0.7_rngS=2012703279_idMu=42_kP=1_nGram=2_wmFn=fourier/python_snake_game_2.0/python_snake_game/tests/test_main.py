"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main components without requiring GUI interaction.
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
    window_width = 800
    window_height = 600
    initial_snake_position = (100, 100)
    initial_snake_direction = (1, 0)
    segment_size = 20
    
    # Act
    game = Game(
        window_width=window_width,
        window_height=window_height,
        initial_snake_position=initial_snake_position,
        initial_snake_direction=initial_snake_direction,
        segment_size=segment_size
    )
    
    # Assert
    assert game.window_width == window_width
    assert game.window_height == window_height
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert not game.running
    assert game.score == 0


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)  # Moving right
    segment_size = 20
    
    snake = Snake(
        initial_position=initial_position,
        initial_direction=initial_direction,
        segment_size=segment_size
    )
    
    # Act
    snake.move()
    
    # Assert
    expected_head_position = (120, 100)  # Moved right by segment_size
    assert snake.get_head_position() == expected_head_position
    assert len(snake.get_all_positions()) == 1  # Should still have only one segment


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)
    segment_size = 20
    
    snake = Snake(
        initial_position=initial_position,
        initial_direction=initial_direction,
        segment_size=segment_size
    )
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.get_all_positions()) == 2  # Should now have two segments
    # Both segments should be at the same position initially (since we didn't move)
    assert snake.get_all_positions()[0] == initial_position
    assert snake.get_all_positions()[1] == initial_position


def test_food_generation():
    """Test that food generates at a valid position."""
    # Arrange
    grid_width = 40  # 800 / 20
    grid_height = 30  # 600 / 20
    segment_size = 20
    
    food = Food(
        grid_width=grid_width,
        grid_height=grid_height,
        segment_size=segment_size
    )
    
    # Act
    original_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert original_position != new_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    # Check that position is within grid bounds
    assert 0 <= new_position[0] < grid_width * segment_size
    assert 0 <= new_position[1] < grid_height * segment_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    segment_size = 20
    
    # Test food collision
    snake_segments = [(40, 40)]  # Head at (40, 40)
    food_position = (40, 40)     # Food at same position
    
    # Act & Assert
    result = Collision.check_food_collision(snake_segments, food_position, segment_size)
    assert result is True
    
    # Test non-collision case
    snake_segments = [(40, 40)]
    food_position = (60, 60)  # Different position
    
    result = Collision.check_food_collision(snake_segments, food_position, segment_size)
    assert result is False


def test_wall_collision():
    """Test wall collision detection."""
    # Arrange
    segment_size = 20
    window_width = 800
    window_height = 600
    
    # Test collision with left wall
    head_position = (-10, 100)
    result = Collision.check_wall_collision(head_position, window_width, window_height, segment_size)
    assert result is True
    
    # Test collision with top wall
    head_position = (100, -10)
    result = Collision.check_wall_collision(head_position, window_width, window_height, segment_size)
    assert result is True
    
    # Test collision with right wall
    head_position = (810, 100)
    result = Collision.check_wall_collision(head_position, window_width, window_height, segment_size)
    assert result is True
    
    # Test collision with bottom wall
    head_position = (100, 610)
    result = Collision.check_wall_collision(head_position, window_width, window_height, segment_size)
    assert result is True
    
    # Test no collision case
    head_position = (100, 100)
    result = Collision.check_wall_collision(head_position, window_width, window_height, segment_size)
    assert result is False


def test_self_collision():
    """Test self collision detection."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)
    segment_size = 20
    
    snake = Snake(
        initial_position=initial_position,
        initial_direction=initial_direction,
        segment_size=segment_size
    )
    
    # Add some body segments
    snake.segments.extend([(80, 100), (60, 100)])
    
    # Act & Assert
    # No self collision yet
    assert snake.check_collision_with_self() is False
    
    # Make snake collide with itself by moving to a position where head overlaps body
    snake.segments[0] = (60, 100)  # Move head to overlap with second segment
    
    # Act & Assert
    assert snake.check_collision_with_self() is True


def test_game_loop_integration():
    """Test basic game loop integration without actual rendering."""
    # Arrange
    with patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip') as mock_flip, \
         patch('pygame.font.Font') as mock_font, \
         patch('pygame.time.wait') as mock_wait:
        
        # Setup mocks
        mock_screen = MagicMock()
        mock_set_mode.return_value = mock_screen
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        mock_font_instance = MagicMock()
        mock_font.return_value = mock_font_instance
        mock_font_instance.render.return_value = MagicMock()
        
        # Create game instance
        game = Game(window_width=800, window_height=600, segment_size=20)
        
        # Act
        with patch.object(game, 'handle_input') as mock_handle_input, \
             patch.object(game, 'update_game_state') as mock_update_state, \
             patch.object(game, 'render') as mock_render:
            
            # Mock the internal game loop
            game.running = True
            
            # Run one iteration
            game.handle_input()
            game.update_game_state()
            game.render()
            
            # Assert
            assert mock_handle_input.called
            assert mock_update_state.called
            assert mock_render.called
            assert mock_screen.fill.called
            assert mock_screen.blit.called
            assert mock_flip.called
            assert mock_wait.called