"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main game components without
relying on the graphical UI.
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
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert game._fps == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Initial state
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)
    assert snake.segments == [(100, 100)]
    
    # Move the snake
    snake.move()
    
    # After one move, head should be at (120, 100) since segment_size is 20
    assert snake.head == (120, 100)
    assert snake.segments == [(120, 100)]


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    
    # Should now have 2 segments
    assert len(snake.segments) == 2
    assert snake.segments[1] == (100, 100)  # Tail should be at original head position


def test_food_generation():
    """Test that food generates at valid positions."""
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    
    # Initial position should be valid (aligned to grid)
    pos = food.position
    assert pos[0] % 20 == 0
    assert pos[1] % 20 == 0
    assert 0 <= pos[0] <= 780  # 800 - 20
    assert 0 <= pos[1] <= 580  # 600 - 20
    
    # Generate new food
    old_pos = food.position
    food.generate_food()
    
    # New position should be different and still valid
    new_pos = food.position
    assert new_pos != old_pos
    assert new_pos[0] % 20 == 0
    assert new_pos[1] % 20 == 0
    assert 0 <= new_pos[0] <= 780
    assert 0 <= new_pos[1] <= 580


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
    """Test collision detection between snake and itself."""
    collision = Collision(segment_size=20)
    
    # No collision when snake has only one segment
    snake_segments = [(100, 100)]
    assert collision.check_self_collision(snake_segments) is False
    
    # No collision when snake doesn't collide with itself
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision(snake_segments) is False
    
    # Collision when snake head hits its body
    snake_segments = [(100, 100), (80, 100), (100, 100)]
    assert collision.check_self_collision(snake_segments) is True


def test_game_run_with_mocked_events():
    """Test that game runs correctly with mocked events."""
    # Mock pygame functions to avoid actual window creation
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock_class, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.event.peek') as mock_event_peek:
        
        # Setup mocks
        mock_clock = MagicMock()
        mock_clock_class.return_value = mock_clock
        mock_event_get.return_value = []
        mock_event_peek.return_value = False
        
        # Create game instance
        game = Game()
        
        # Mock the snake and food to avoid complex behavior
        game._snake = MagicMock()
        game._food = MagicMock()
        game._collision = MagicMock()
        
        # Mock methods to simulate game flow
        game._snake.move = MagicMock()
        game._snake.segments = [(100, 100)]
        game._food.position = (120, 100)
        game._collision.check_collision.return_value = False
        game._collision.check_self_collision.return_value = False
        
        # Mock game loop conditions
        game._game_over = False
        game._snake.move.side_effect = [None] * 5  # Allow 5 iterations
        game._collision.check_collision.side_effect = [False] * 5
        game._collision.check_self_collision.side_effect = [False] * 5
        
        # Run game for a few iterations
        result = game.run_game()
        
        # Verify expected behavior
        assert result == "Game Over" or result == "Quit"
        # Verify that clock.tick was called
        mock_clock.tick.assert_called()