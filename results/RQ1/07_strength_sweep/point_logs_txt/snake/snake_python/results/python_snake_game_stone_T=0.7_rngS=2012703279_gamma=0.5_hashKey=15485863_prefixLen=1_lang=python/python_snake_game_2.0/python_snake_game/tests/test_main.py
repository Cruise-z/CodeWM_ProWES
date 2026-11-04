"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game mechanics without requiring graphical rendering.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert game._segment_size == 20


def test_snake_movement():
    """Test basic snake movement functionality."""
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # Test initial state
    assert snake.head == initial_position
    assert snake.direction == (1, 0)  # Moving right
    
    # Test movement
    snake.move()
    expected_head = (220, 200)  # Moved 20 pixels right
    assert snake.head == expected_head
    
    # Test direction change
    snake.change_direction((0, -1))  # Up
    snake.move()
    expected_head = (220, 180)  # Moved 20 pixels up
    assert snake.head == expected_head


def test_food_generation():
    """Test food generation logic."""
    food = Food(40, 30)
    
    # Test initial position
    assert food.position is not None
    
    # Test that food can be generated with snake body
    snake_body = [(100, 100), (80, 100), (60, 100)]
    food.generate_food(snake_body)
    
    # Food position should not collide with snake body
    assert food.position not in snake_body


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision(40, 30)
    
    # Test wall collision - inside bounds
    assert collision.check_wall_collision((100, 100)) is False
    
    # Test wall collision - outside bounds
    assert collision.check_wall_collision((-10, 100)) is True
    assert collision.check_wall_collision((810, 100)) is True
    assert collision.check_wall_collision((100, -10)) is True
    assert collision.check_wall_collision((100, 610)) is True
    
    # Test self collision
    snake_body = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with itself
    assert collision.check_self_collision(snake_body) is True
    
    # Test no self collision
    snake_body = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision(snake_body) is False
    
    # Test food collision
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_food_collision(snake_head, food_position) is True
    
    # Test no food collision
    snake_head = (100, 100)
    food_position = (120, 100)
    assert collision.check_food_collision(snake_head, food_position) is False


@patch('pygame.event.get')
@patch('pygame.display.quit')
@patch('pygame.quit')
@patch('pygame.time.Clock')
def test_game_run_loop(mock_clock, mock_pygame_quit, mock_display_quit, mock_event_get):
    """Test that the game loop can run without errors."""
    # Setup mocks
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Create game instance
    game = Game(screen_width=400, screen_height=300)
    
    # Mock the drawing methods to avoid pygame dependency
    with patch.object(game, '_draw_game') as mock_draw:
        with patch.object(game, '_update_game_state') as mock_update:
            # Run game for a short time
            result = game.run_game()
            
            # Verify expected behavior
            assert result in ["game_over", "quit"]
            mock_update.assert_called()
            mock_draw.assert_called()
            mock_clock_instance.tick.assert_called_once_with(10)