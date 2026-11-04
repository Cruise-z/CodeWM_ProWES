"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the main components
can be imported and work together correctly without UI dependencies.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Test imports - these should be the same modules used in Main.py
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_imports_work_correctly():
    """Test that all required modules can be imported successfully."""
    # This test ensures the imports in the __init__.py work as expected
    from python_snake_game import Game as ImportedGame
    from python_snake_game import Snake as ImportedSnake
    from python_snake_game import Food as ImportedFood
    from python_snake_game import Collision as ImportedCollision
    
    assert ImportedGame is Game
    assert ImportedSnake is Snake
    assert ImportedFood is Food
    assert ImportedCollision is Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.game_over is False
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    
    assert len(snake.get_segments()) == 1
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)  # Right direction by default


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food()
    
    assert food.position is not None
    assert food.grid_width == 20
    assert food.grid_height == 20
    assert food.segment_size == 20


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    collision = Collision()
    
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved one segment size in current direction (right)
    expected_new_head = (initial_head[0] + snake.segment_size, initial_head[1])
    assert snake.head == expected_new_head
    
    # Body should be one less segment than before
    assert len(snake.get_segments()) == 1


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Store initial segments count
    initial_segments = len(snake.get_segments())
    
    # Grow the snake
    snake.grow()
    
    # Should have one more segment
    assert len(snake.get_segments()) == initial_segments + 1
    
    # Last segment should be at the same position as the previous tail
    assert snake.get_segments()[-1] == snake.get_segments()[-2]


def test_food_generation():
    """Test food generation logic."""
    snake = Snake(initial_position=(100, 100))
    food = Food()
    
    # Generate food avoiding snake segments
    snake_segments = snake.get_segments()
    food.generate_food(snake_segments)
    
    # Food position should not overlap with snake segments
    assert food.get_position() not in snake_segments


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision()
    snake = Snake(initial_position=(100, 100))
    
    # Test wall collision - head outside bounds
    wall_collision = collision.check_wall_collision((-10, 100))
    assert wall_collision is True
    
    # Test wall collision - head inside bounds
    no_wall_collision = collision.check_wall_collision((100, 100))
    assert no_wall_collision is False
    
    # Test self collision - head collides with body
    # We'll create a scenario where head is at same position as body
    snake.move()  # Move once to add segment
    body_segments = snake.body
    head_position = snake.head
    self_collision = collision.check_self_collision(head_position, body_segments)
    assert self_collision is False  # In this simple case, no self collision
    
    # Test food collision
    food_pos = (100, 100)
    food_collision = collision.check_food_collision(head_position, food_pos)
    assert food_collision is True


def test_game_state_update():
    """Test game state updates without UI dependencies."""
    game = Game()
    
    # Mock the pygame functionalities to avoid actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'):
        
        # Setup mocks for events
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Setup clock mock
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Call update game state
        game._update_game_state()
        
        # Verify no game over yet
        assert game.game_over is False
        
        # Verify score unchanged
        assert game.score == 0


if __name__ == "__main__":
    # Run the tests if this file is executed directly
    pytest.main([__file__, "-v"])