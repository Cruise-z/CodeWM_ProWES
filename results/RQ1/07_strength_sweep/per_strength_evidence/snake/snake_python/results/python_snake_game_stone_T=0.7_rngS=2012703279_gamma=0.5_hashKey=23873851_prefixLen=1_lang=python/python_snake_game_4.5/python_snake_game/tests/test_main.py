"""
Protocol-level test for the Snake game.

This test ensures basic runtime wiring and one small core rule
are working correctly according to the project design.
"""

import sys
from unittest.mock import patch, MagicMock

# Import the modules that should be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game(20, 20)
    
    assert game is not None
    assert game.score == 0
    assert game.game_over is False
    assert game._width == 20
    assert game._height == 20


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    
    assert snake is not None
    assert len(snake.segments) == 3
    assert snake.head == (10, 10)
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(20, 20)
    
    assert food is not None
    assert food.position[0] >= 0
    assert food.position[0] < 20
    assert food.position[1] >= 0
    assert food.position[1] < 20


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a snake at position (10, 10)
    snake = Snake([(10, 10)])
    
    # Create food at the same position
    food = Food(20, 20)
    food._position = (10, 10)
    
    # Check collision with food
    assert Collision.check_food_collision(snake, food) is True
    
    # Check collision with boundary (outside bounds)
    snake_outside = Snake([(20, 10)])  # Beyond right boundary
    assert Collision.check_boundary_collision(snake_outside, 20, 20) is True
    
    # Check collision with self (head overlapping with body)
    snake_self_collision = Snake([(10, 10), (10, 10)])  # Head overlaps with body
    assert Collision.check_self_collision(snake_self_collision) is True


def test_game_reset():
    """Test that the Game can be reset correctly."""
    game = Game(20, 20)
    
    # Modify game state
    game._score = 5
    game._game_over = True
    game._snake.grow()
    
    # Reset game
    game.reset_game()
    
    assert game.score == 0
    assert game.game_over is False
    assert len(game._snake.segments) == 3  # Default size
    assert game._snake._direction == (1, 0)  # Default direction


def test_main_function_wiring():
    """Test the basic wiring of the main function (runtime bootstrap)."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.quit') as mock_quit:
        
        # Setup mocks
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        mock_events.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # This should not raise any exceptions
        game = Game()
        status = game.run_game()
        
        # Verify pygame was called
        mock_init.assert_called_once()
        mock_quit.assert_called_once()
        
        # Status should be success or game_over
        assert status in ["success", "game_over"]


if __name__ == "__main__":
    # Run all tests
    test_game_initialization()
    test_snake_initialization()
    test_food_initialization()
    test_collision_detection()
    test_game_reset()
    test_main_function_wiring()
    print("All tests passed!")