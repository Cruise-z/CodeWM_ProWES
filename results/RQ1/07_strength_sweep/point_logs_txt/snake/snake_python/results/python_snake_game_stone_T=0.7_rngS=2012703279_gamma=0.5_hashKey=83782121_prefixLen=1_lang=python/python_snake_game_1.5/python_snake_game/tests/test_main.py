"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It tests the integration between the main game components without requiring
a graphical interface.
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
    
    assert game.score == 0
    assert game.game_over is False
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)
    
    # Move the snake
    snake.move()
    
    # Verify new position
    assert snake.head == (120, 100)


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Verify initial segments
    assert len(snake.segments) == 1
    assert snake.segments[0] == (100, 100)
    
    # Grow the snake
    snake.grow()
    
    # Verify new segment was added
    assert len(snake.segments) == 2
    assert snake.segments[1] == (100, 100)


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    
    # Verify initial position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different (may be the same due to randomness, but valid)
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] % 20 == 0  # Should align with grid
    assert food.position[1] % 20 == 0  # Should align with grid


def test_collision_detection():
    """Test collision detection between snake and food."""
    collision = Collision(segment_size=20)
    
    # Test collision when snake head is at food position
    snake_segments = [(100, 100)]
    food_position = (100, 100)
    
    assert collision.check_collision(snake_segments, food_position) is True
    
    # Test no collision when snake head is not at food position
    snake_segments = [(100, 100)]
    food_position = (120, 100)
    
    assert collision.check_collision(snake_segments, food_position) is False


def test_self_collision_detection():
    """Test self-collision detection."""
    collision = Collision(segment_size=20)
    
    # Test no self collision (head alone)
    snake_segments = [(100, 100)]
    
    assert collision.check_self_collision(snake_segments) is False
    
    # Test self collision (head collides with body)
    snake_segments = [(100, 100), (80, 100), (60, 100), (100, 100)]
    
    assert collision.check_self_collision(snake_segments) is True
    
    # Test no self collision (head doesn't collide with body)
    snake_segments = [(100, 100), (80, 100), (60, 100), (40, 100)]
    
    assert collision.check_self_collision(snake_segments) is False


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.quit')
def test_game_run(mock_pygame_quit, mock_clock, mock_event_get, 
                  mock_display_flip, mock_set_mode, mock_pygame_init):
    """Test that the game can run without errors."""
    # Mock pygame functions to avoid actual graphics
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_clock.return_value.tick.return_value = None
    
    # Create a game instance
    game = Game()
    
    # Mock the screen to avoid actual display creation
    with patch.object(game, '_render') as mock_render:
        # Run the game (this should not raise an exception)
        result = game.run_game()
        
        # Verify expected result
        assert result == "game_over"
        
        # Verify pygame functions were called
        mock_pygame_init.assert_called_once()
        mock_set_mode.assert_called_once()
        mock_pygame_quit.assert_called_once()
        
        # Verify render was called at least once
        assert mock_render.called