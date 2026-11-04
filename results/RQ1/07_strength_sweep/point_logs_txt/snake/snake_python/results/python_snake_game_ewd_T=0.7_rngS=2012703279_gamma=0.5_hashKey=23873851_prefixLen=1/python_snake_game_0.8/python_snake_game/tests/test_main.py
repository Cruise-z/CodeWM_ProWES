"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game functionality without relying on the UI.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert isinstance(game, Game)
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Horizontal snake
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.segments == [(5, 5), (4, 5), (3, 5)]
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check new position
    assert snake.head == (6, 5)
    assert snake.segments == [(6, 5), (5, 5), (4, 5)]


def test_food_generation():
    """Test food generation logic."""
    food = Food(10, 10)
    
    # Generate food
    food.generate_food()
    
    # Check that food has a valid position
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision(10, 10)
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    
    # Test no collision
    result = collision.check_collision(snake, food)
    assert result == "none"
    
    # Test food collision
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head
    result = collision.check_collision(snake, food)
    assert result == "food"
    
    # Test wall collision
    snake = Snake([(-1, 5)])  # Head out of bounds
    result = collision.check_collision(snake, food)
    assert result == "wall"
    
    # Test self collision
    snake = Snake([(5, 5), (5, 5)])  # Self collision at head
    result = collision.check_collision(snake, food)
    assert result == "self"


def test_game_integration():
    """Test integration of core components in a minimal scenario."""
    # Mock pygame to avoid initialization issues
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Create a simple event to simulate key press
        mock_event = MagicMock()
        mock_event.type = 256  # pygame.QUIT
        mock_event_get.return_value = [mock_event]
        
        # Create game instance
        game = Game()
        
        # Try to run game for a short time (this would normally block)
        # We're just checking that it doesn't crash during initialization
        try:
            # This should not raise an exception
            assert hasattr(game, '_snake')
            assert hasattr(game, '_food')
            assert hasattr(game, '_collision')
            assert hasattr(game, '_game_over')
            assert hasattr(game, '_score')
        except Exception as e:
            assert False, f"Game initialization failed: {e}"


def test_runtime_wiring():
    """Test that all required modules can be imported and used together."""
    # Test imports work correctly
    from python_snake_game import Game, Snake, Food, Collision
    
    # Test instantiation
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Test basic interactions
    assert game.score == 0
    assert snake.head == (5, 10)  # Default position
    assert food.position is not None
    assert collision._grid_width == 20
    assert collision._grid_height == 15