"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_running')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    assert snake is not None
    assert hasattr(snake, '_body')
    assert hasattr(snake, '_direction')
    assert len(snake.body) == 1
    assert snake.head == (10, 10)


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food(20, 15)
    assert food is not None
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    assert hasattr(food, '_position')
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class can be instantiated properly."""
    collision = Collision()
    assert collision is not None


def test_snake_movement():
    """Test that the Snake can move properly."""
    snake = Snake((5, 5))
    initial_head = snake.head
    snake.move()
    assert snake.head != initial_head
    assert snake.head == (6, 5)  # Moving right by default


def test_snake_growth():
    """Test that the Snake can grow properly."""
    snake = Snake((5, 5))
    initial_length = len(snake.body)
    snake.grow()
    assert len(snake.body) == initial_length + 1


def test_food_generation():
    """Test that Food can generate new positions."""
    food = Food(20, 15)
    initial_position = food.position
    food.generate_food()
    assert food.position != initial_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    snake = Snake((5, 5))
    food = Food(20, 15)
    
    # Test food collision
    food._position = (5, 5)  # Place food at snake head
    assert Collision.check_food_collision(snake, food) is True
    
    # Test boundary collision (outside grid)
    snake = Snake((-1, 5))
    assert Collision.check_boundary_collision(snake, 20, 15) is True
    
    # Test self collision
    snake = Snake((5, 5))
    snake._body = [(5, 5), (6, 5), (5, 5)]  # Create self collision
    assert Collision.check_self_collision(snake) is True


def test_game_score():
    """Test that the Game correctly tracks score."""
    game = Game()
    assert game.score == 0
    # Since we're not running the full game loop, we can't test score incrementation
    # but we verify the property exists and works as expected


def test_main_function_runtime_wiring():
    """Test that the main function can be called without errors."""
    # Mock pygame to avoid actual initialization during testing
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Setup mock events to simulate game exit
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Import main function from Main.py
        from Main import main
        # Call main function and ensure it returns success
        result = main()
        assert result == "success"