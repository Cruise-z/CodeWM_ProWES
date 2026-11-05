"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
by testing the collision detection functionality.
"""

import pytest
from unittest.mock import Mock, patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(screen_width=800, screen_height=600, segment_size=20, initial_snake_length=3)
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.running is True
    assert game.snake is not None
    assert game.food is not None


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    assert len(snake.get_segments()) == 3
    assert snake.direction == (1, 0)  # Starting direction is right
    assert snake.get_head().x == 100
    assert snake.get_head().y == 100


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(screen_width=800, screen_height=600, segment_size=20)
    
    # Check that food position is within valid bounds
    assert 0 <= food.get_position().x <= 780  # 800 - 20 (segment size)
    assert 0 <= food.get_position().y <= 580  # 600 - 20 (segment size)


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Create snake head at position (100, 100)
    snake_head = Mock()
    snake_head.colliderect = Mock(return_value=True)
    
    # Create food at same position
    food_position = Mock()
    
    # Test snake-food collision
    result = Collision.check_snake_food_collision(snake_head, food_position)
    assert result is True
    
    # Test boundary collision - head outside screen
    snake_head.left = -10
    result = Collision.check_snake_boundary_collision(snake_head, 800, 600, 20)
    assert result is True
    
    # Test boundary collision - head inside screen
    snake_head.left = 100
    result = Collision.check_snake_boundary_collision(snake_head, 800, 600, 20)
    assert result is False
    
    # Test self collision - head colliding with body
    segments = [Mock(), Mock()]
    segments[0].colliderect = Mock(return_value=True)
    segments[1].colliderect = Mock(return_value=False)
    result = Collision.check_snake_self_collision(segments, 20)
    assert result is True
    
    # Test self collision - no collision
    segments[0].colliderect = Mock(return_value=False)
    result = Collision.check_snake_self_collision(segments, 20)
    assert result is False


def test_game_run_method():
    """Test that game run method returns correct status."""
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.quit'), \
         patch('pygame.time.Clock') as mock_clock:
        
        # Setup mock clock to avoid real sleep
        mock_tick = Mock()
        mock_clock.return_value.tick = mock_tick
        
        game = Game()
        
        # Mock the running state to exit immediately
        game.running = False
        
        result = game.run_game()
        
        assert result == "game_over"
        mock_tick.assert_called_once_with(10)


def test_snake_movement():
    """Test that snake movement updates position correctly."""
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Store initial positions
    initial_positions = [seg.copy() for seg in snake.get_segments()]
    
    # Move the snake
    snake.move()
    
    # Check that head moved in current direction (right)
    head = snake.get_head()
    assert head.x == 120  # Moved 20 pixels to the right
    assert head.y == 100
    
    # Check that body segments shifted
    body = snake.get_body()
    assert body[0].x == 100  # First body segment moved to previous head position
    assert body[0].y == 100
    assert body[1].x == 80   # Second body segment moved to previous first body position
    assert body[1].y == 100


def test_snake_growth():
    """Test that snake grows when instructed."""
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    initial_length = len(snake.get_segments())
    
    # Grow the snake
    snake.grow()
    
    # Check that length increased by 1
    new_length = len(snake.get_segments())
    assert new_length == initial_length + 1
    
    # Check that new segment was added at the tail
    tail = snake.get_segments()[-1]
    assert tail.x == 60  # Previous tail position
    assert tail.y == 100


def test_snake_direction_change():
    """Test that snake changes direction correctly."""
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to change to opposite direction (should not change)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)  # Should remain unchanged
    
    # Change direction to left
    snake.change_direction((-1, 0))
    assert snake.direction == (-1, 0)


def test_food_generation():
    """Test that food generates at valid positions."""
    food = Food(screen_width=800, screen_height=600, segment_size=20)
    initial_pos = food.get_position().copy()
    
    # Generate new food
    food.generate_food()
    
    # Check that new position is different
    new_pos = food.get_position()
    assert new_pos != initial_pos
    
    # Check that new position is within valid bounds
    assert 0 <= new_pos.x <= 780
    assert 0 <= new_pos.y <= 580