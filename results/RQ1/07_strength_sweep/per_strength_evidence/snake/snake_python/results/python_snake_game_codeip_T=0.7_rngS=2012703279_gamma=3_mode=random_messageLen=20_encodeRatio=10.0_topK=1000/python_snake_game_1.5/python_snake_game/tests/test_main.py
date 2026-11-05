"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main components without UI dependencies.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(width=10, height=10)
    
    assert game._width == 10
    assert game._height == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert not game._running


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(5, 5))
    
    # Test initial state
    assert snake.head == (5, 5)
    assert len(snake.body) == 1
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    assert snake.head == (6, 5)
    assert len(snake.body) == 1  # No growth yet
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    
    assert snake.head == (6, 6)
    assert len(snake.body) == 1


def test_snake_growth():
    """Test snake growth when eating food."""
    snake = Snake(initial_position=(5, 5))
    
    # Grow the snake
    snake.grow()
    snake.move()  # This should now add a segment
    
    assert len(snake.body) == 2
    assert snake.head == (6, 5)  # Head moved one step
    
    # Grow again
    snake.grow()
    snake.move()
    
    assert len(snake.body) == 3
    assert snake.head == (7, 5)


def test_food_generation():
    """Test food generation at valid positions."""
    food = Food(width=10, height=10, initial_position=(5, 5))
    
    # Generate food at a position that doesn't collide with snake
    snake_body = [(0, 0), (1, 0), (2, 0)]
    food.generate_food(snake_body)
    
    # Verify food position is not on snake body
    assert food.position not in snake_body
    assert 0 <= food.position[0] < 10
    assert 0 <= food.position[1] < 10


def test_collision_detection():
    """Test collision detection logic."""
    # Test self collision
    snake = Snake(initial_position=(5, 5))
    snake.change_direction((1, 0))
    snake.move()
    snake.change_direction((0, 1))
    snake.move()
    snake.change_direction((-1, 0))
    snake.move()  # This creates a self collision
    
    # Create a collision checker
    collision = Collision()
    
    # Check for self collision
    assert Collision.check_snake_self_collision(snake) == True
    
    # Test boundary collision
    snake2 = Snake(initial_position=(0, 0))
    snake2.change_direction((-1, 0))  # Try to go left from edge
    snake2.move()
    
    assert Collision.check_snake_boundary_collision(snake2, 10, 10) == True
    
    # Test food collision
    snake3 = Snake(initial_position=(0, 0))
    food = Food(10, 10, initial_position=(0, 0))
    
    assert Collision.check_snake_food_collision(snake3, food) == True


def test_game_loop_integration():
    """Test the integration of game components in a minimal scenario."""
    # Mock pygame to avoid actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events:
        
        # Setup mocks
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock events to simulate key presses and quit
        mock_events.side_effect = [
            [MagicMock(type=pygame.KEYDOWN, key=pygame.K_RIGHT)],  # Right arrow
            [MagicMock(type=pygame.KEYDOWN, key=pygame.K_UP)],     # Up arrow
            [MagicMock(type=pygame.QUIT)]                          # Quit event
        ]
        
        # Create game instance
        game = Game(width=10, height=10)
        
        # Test that the game can be initialized and run without errors
        # We won't actually run the full game loop due to mocking complexity
        # But we can verify the components work together
        assert game._snake is not None
        assert game._food is not None
        assert game._width == 10
        assert game._height == 10
        
        # Test that we can check collisions
        food_collision, self_collision, boundary_collision = Collision.check_all_collisions(
            game._snake, game._food, game._width, game._height
        )
        
        # Initially no collisions should occur
        assert food_collision == False
        assert self_collision == False
        assert boundary_collision == False


if __name__ == "__main__":
    # Run tests if this file is executed directly
    pytest.main([__file__, "-v"])