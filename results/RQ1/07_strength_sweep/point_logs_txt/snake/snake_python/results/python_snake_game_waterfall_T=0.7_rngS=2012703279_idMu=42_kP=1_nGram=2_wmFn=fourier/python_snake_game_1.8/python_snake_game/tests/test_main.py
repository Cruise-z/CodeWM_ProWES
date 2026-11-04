"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule
are functioning correctly according to the project protocol.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.running is False


def test_snake_movement():
    """Test that the Snake can move in different directions."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Test initial position
    assert snake.get_head_position() == (100, 100)
    
    # Move right
    snake.move()
    assert snake.get_head_position() == (120, 100)
    
    # Change direction up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.get_head_position() == (120, 80)


def test_food_generation():
    """Test that Food can generate positions within the grid."""
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    
    # Generate food multiple times to ensure randomness
    for _ in range(10):
        food.generate_food()
        pos = food.get_position()
        # Position should be within the grid bounds
        assert 0 <= pos[0] < 200  # 10 * 20
        assert 0 <= pos[1] < 200  # 10 * 20


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple collision detector
    collision = Collision(grid_width=10, grid_height=10, segment_size=20)
    
    # Create a snake at the origin
    snake = Snake(initial_position=(0, 0), initial_direction=(1, 0))
    
    # Create food at the same position as snake head
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    food.set_position((0, 0))
    
    # Check collision - should detect food
    result = collision.check_collision(snake, food)
    assert result == "food"


def test_game_run_game_method():
    """Test that run_game method can be called without errors."""
    # Mock pygame functions to avoid actual window creation
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock'), \
         patch('pygame.font.Font'), \
         patch('pygame.event.get') as mock_event_get:
        
        # Setup mock events to exit immediately
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        game = Game()
        
        # This should not raise an exception
        result = game.run_game()
        
        # Should return "quit" due to our mock event
        assert result == "quit"


if __name__ == "__main__":
    pytest.main([__file__])