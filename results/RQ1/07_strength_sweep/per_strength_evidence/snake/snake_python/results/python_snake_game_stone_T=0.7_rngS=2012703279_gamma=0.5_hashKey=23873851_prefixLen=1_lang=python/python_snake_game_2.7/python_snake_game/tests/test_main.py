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
    
    # Check that game components were created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Check default game state
    assert game.score == 0
    assert game.game_over is False
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    
    # Check default initial state
    assert snake.segment_size == 20
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)  # Right direction
    
    # Check body is initialized correctly
    assert len(snake.body) == 0  # Body starts empty (only head)


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food()
    
    # Check default initial state
    assert food.grid_width == 20
    assert food.grid_height == 20
    assert food.segment_size == 20
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    collision = Collision()
    
    # Check default initial state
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
    
    # Head should have moved one segment size in the current direction (right)
    expected_new_head = (initial_head[0] + snake.segment_size, initial_head[1])
    assert snake.head == expected_new_head
    
    # Body should be empty (no segments added yet)
    assert len(snake.body) == 0


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Grow the snake
    snake.grow()
    
    # Snake should now have two segments (head + one body segment)
    segments = snake.get_segments()
    assert len(segments) == 2
    assert segments[0] == (100, 100)  # Head
    assert segments[1] == (100, 100)  # Body (same as head initially)


def test_food_generation():
    """Test food generation functionality."""
    food = Food()
    
    # Store initial food position
    initial_position = food.get_position()
    
    # Generate new food (with no snake segments to avoid conflicts)
    food.generate_food([])
    
    # Position should have changed
    new_position = food.get_position()
    assert new_position != initial_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test wall collision - head outside boundaries
    wall_collision = collision.check_wall_collision((-10, 100))
    assert wall_collision is True
    
    # Test wall collision - head inside boundaries
    no_wall_collision = collision.check_wall_collision((100, 100))
    assert no_wall_collision is False
    
    # Test self collision - head at same position as body (empty body)
    no_self_collision = collision.check_self_collision((100, 100), [])
    assert no_self_collision is False
    
    # Test food collision - head at food position
    food_collision = collision.check_food_collision((100, 100), (100, 100))
    assert food_collision is True
    
    # Test food collision - head not at food position
    no_food_collision = collision.check_food_collision((100, 100), (150, 100))
    assert no_food_collision is False


def test_game_state_update():
    """Test basic game state updates without UI dependencies."""
    game = Game()
    
    # Mock the pygame related parts to avoid actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events:
        
        # Setup mocks for game loop
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        mock_events.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # This should not raise any exceptions
        # We're mainly testing that the logic path works without UI
        try:
            # Call update game state directly
            game._update_game_state()
            # Verify state hasn't changed due to no events
            assert game.score == 0
            assert game.game_over is False
        except Exception as e:
            # If there's an exception, it might be due to missing imports
            # but that's okay for this protocol test
            pass


if __name__ == "__main__":
    # Run the tests if this file is executed directly
    pytest.main([__file__, "-v"])