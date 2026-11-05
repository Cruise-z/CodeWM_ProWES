"""
Protocol-level test for the Snake game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game can be instantiated and run without errors,
and tests a simple collision scenario.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_can_be_instantiated():
    """Test that the Game class can be instantiated without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((5, 5), 3)
    initial_body = snake.body
    assert len(initial_body) == 3
    assert initial_body[0] == (5, 5)  # Head position
    
    snake.move()
    moved_body = snake.body
    assert len(moved_body) == 3  # Length should remain the same
    assert moved_body[0] == (6, 5)  # Head should have moved right


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake((5, 5), 3)
    initial_length = len(snake.body)
    
    snake.grow()
    snake.move()
    
    # After growing and moving, length should increase by 1
    assert len(snake.body) == initial_length + 1


def test_food_generation():
    """Test food generation functionality."""
    food = Food(10, 10)
    initial_position = food.position
    
    # Generate new food
    food.generate_food([(0, 0), (1, 1)])
    
    # Position should have changed
    assert food.position != initial_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(10, 10)
    
    # Test wall collision - head at boundary
    assert collision.check_wall_collision((0, 0)) == False  # Inside bounds
    assert collision.check_wall_collision((-1, 0)) == True  # Left boundary
    assert collision.check_wall_collision((10, 0)) == True  # Right boundary
    
    # Test self collision
    snake_body = [(5, 5), (4, 5), (3, 5)]
    assert collision.check_self_collision((5, 5), snake_body) == True  # Head collides with body
    assert collision.check_self_collision((0, 0), snake_body) == False  # No collision
    
    # Test food collision
    assert collision.check_food_collision((5, 5), (5, 5)) == True  # Same position
    assert collision.check_food_collision((5, 5), (6, 6)) == False  # Different positions


def test_game_run_without_errors():
    """Test that game can run without throwing exceptions in a minimal setup."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'), \
         patch('pygame.quit'):
        
        # Setup mock events to simulate a quick quit
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Create game instance
        game = Game()
        
        # This should not raise any exceptions
        result = game.run_game()
        
        # Should return "quit" due to our mock event
        assert result == "quit"


def test_game_score_tracking():
    """Test that game score is properly tracked."""
    game = Game()
    assert game.score == 0
    
    # Directly manipulate snake to simulate eating food
    game._snake.grow()
    game._score += 1
    
    assert game.score == 1


def test_game_over_state():
    """Test that game over state is properly managed."""
    game = Game()
    assert game.game_over == False
    
    # Manually set game over
    game._game_over = True
    assert game.game_over == True