"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It focuses on testing the integration between the main components without UI dependencies.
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
    
    assert isinstance(game, Game)
    assert game.score == 0
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_game_run_game_method_exists():
    """Test that the run_game method exists and is callable."""
    game = Game()
    
    # Check that run_game method exists and is callable
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((5, 5))
    
    # Check initial state
    assert snake.head == (5, 5)
    assert len(snake.segments) == 1
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check new position
    assert snake.head == (6, 5)
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake((5, 5))
    
    # Check initial state
    assert len(snake.segments) == 1
    
    # Grow snake
    snake.grow()
    
    # Check growth
    assert len(snake.segments) == 2
    assert snake.segments[-1] == (5, 5)  # Tail should be at original head position


def test_food_generation():
    """Test food generation functionality."""
    food = Food(10, 10)
    
    # Check initial position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Test boundary collision (snake at edge)
    snake = Snake((0, 5))  # Head at boundary
    assert collision.check_boundary_collision(snake) == True
    
    # Test no boundary collision
    snake = Snake((5, 5))  # Head within bounds
    assert collision.check_boundary_collision(snake) == False
    
    # Test self collision (head collides with body)
    snake = Snake((5, 5))
    snake.grow()  # Add a segment
    snake.move()  # Move to create collision
    assert collision.check_self_collision(snake) == True
    
    # Test no self collision
    snake = Snake((5, 5))
    assert collision.check_self_collision(snake) == False
    
    # Test food collision
    food.position = (5, 5)  # Place food at snake head
    assert collision.check_food_collision(snake, food) == True


def test_game_state_updates():
    """Test that game state updates properly during gameplay."""
    game = Game(10, 10, (5, 5))
    
    # Mock the pygame methods to avoid actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events:
        
        # Setup mocks
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        mock_events.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Mock the update and render methods
        with patch.object(game, '_update_game_state') as mock_update, \
             patch.object(game, '_render') as mock_render:
            
            # Call run_game
            result = game.run_game()
            
            # Verify the method was called
            assert result == "success"
            assert mock_update.called
            assert mock_render.called


if __name__ == "__main__":
    pytest.main([__file__])