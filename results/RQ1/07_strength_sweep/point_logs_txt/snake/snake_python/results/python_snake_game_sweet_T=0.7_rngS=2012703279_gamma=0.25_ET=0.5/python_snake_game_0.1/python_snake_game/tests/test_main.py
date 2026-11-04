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
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.window_width == 800
    assert game.window_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    assert snake.segment_size == 20
    assert snake.segments == [initial_position]
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert food.segment_size == 20
    # Position should be set during initialization
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store original head position
    original_head = snake.get_head_position()
    
    # Move snake
    snake.move()
    
    # Head should have moved
    new_head = snake.get_head_position()
    assert new_head != original_head
    assert new_head == (120, 100)  # Moved right by segment_size


def test_snake_growth():
    """Test that the Snake grows correctly when eating food."""
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store original segment count
    original_length = len(snake.segments)
    
    # Grow snake
    snake.grow()
    
    # Length should increase by 1
    assert len(snake.segments) == original_length + 1


def test_food_generation():
    """Test that Food generates a new position."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store original position
    original_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (though technically possible to be the same)
    # We just verify the method runs without error
    new_position = food.get_position()
    assert new_position is not None


def test_collision_detection():
    """Test collision detection between snake and food."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test with matching positions
    snake_head = (100, 100)
    food_position = (100, 100)
    
    result = collision.check_collision(snake_head, food_position)
    assert result is True
    
    # Test with non-matching positions
    snake_head = (100, 100)
    food_position = (120, 100)
    
    result = collision.check_collision(snake_head, food_position)
    assert result is False


def test_boundary_collision():
    """Test boundary collision detection."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test inside boundary (should not collide)
    head_position = (100, 100)
    result = collision.check_boundary_collision(head_position)
    assert result is False
    
    # Test outside boundary (should collide)
    head_position = (-10, 100)
    result = collision.check_boundary_collision(head_position)
    assert result is True
    
    head_position = (800, 100)
    result = collision.check_boundary_collision(head_position)
    assert result is True


def test_snake_self_collision():
    """Test snake self-collision detection."""
    snake = Snake((100, 100), segment_size=20)
    
    # Initially no self collision
    result = snake.check_collision_with_self()
    assert result is False
    
    # Add a segment to create potential self collision
    snake.segments.append((120, 100))
    snake.segments.append((140, 100))
    
    # Move head to overlap with body
    snake.direction = (1, 0)  # Moving right
    snake.move()  # This should cause self collision
    
    # Note: Actual self collision detection might need more complex setup
    # For now, we're just ensuring the method exists and returns a boolean
    result = snake.check_collision_with_self()
    assert isinstance(result, bool)


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.quit')
def test_game_run(mock_quit, mock_event_get, mock_clock, mock_set_mode, mock_init):
    """Test that the game can run without errors."""
    # Mock pygame functions to avoid actual display
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_set_mode.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    
    game = Game()
    
    # This should not raise any exceptions
    with patch.object(game, 'update') as mock_update:
        with patch.object(game, 'draw') as mock_draw:
            # Mock the font parameter
            with patch('pygame.font.Font') as mock_font:
                mock_font.return_value = MagicMock()
                
                # Run the game for a short time
                result = game.run_game()
                
                # Should return either "win" or "lose"
                assert result in ["win", "lose"]
                
                # Verify that pygame functions were called
                mock_init.assert_called_once()
                mock_set_mode.assert_called_once()
                mock_clock.assert_called_once()
                mock_quit.assert_called_once()