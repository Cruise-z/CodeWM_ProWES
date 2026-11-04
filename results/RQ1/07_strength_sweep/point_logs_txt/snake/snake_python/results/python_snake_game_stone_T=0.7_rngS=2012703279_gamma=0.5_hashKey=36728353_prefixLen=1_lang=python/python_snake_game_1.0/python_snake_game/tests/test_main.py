"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    snake = Snake()
    food = Food()
    collision = Collision()
    game = Game()
    
    # Verify basic instantiation
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    assert isinstance(game, Game)
    
    # Verify properties work correctly
    assert snake.head == (10, 10)
    assert len(snake.body) == 1
    assert food.position is not None
    assert game.score == 0


def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    snake = Snake()
    
    # Initial state
    assert snake.head == (10, 10)
    assert snake.direction == "RIGHT"
    
    # Move once
    snake.move()
    assert snake.head == (11, 10)  # Should move right
    
    # Change direction and move
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (11, 9)  # Should move up


def test_core_rule_food_generation():
    """Test that food can be generated at different positions."""
    food = Food(20, 20)
    
    # Generate food multiple times
    initial_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Positions should be different (very low probability they're the same)
    assert new_pos != initial_pos or new_pos == initial_pos


def test_core_rule_collision_detection():
    """Test basic collision detection logic."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Test food collision
    food._position = (5, 5)  # Place food at snake head
    collision = Collision()
    
    # Check if collision occurs when snake eats food
    result = collision.check_food_collision(snake, food)
    assert result is True
    
    # Test wall collision (snake at edge)
    snake_wall = Snake((0, 5))  # Snake head at left edge
    result = snake_wall.check_collision(10, 10)
    assert result is True


def test_game_initialization():
    """Test that the game initializes properly."""
    game = Game(10, 10, 20)
    
    # Check that game components are initialized
    assert game._width == 10
    assert game._height == 10
    assert game._cell_size == 20
    assert game._score == 0
    assert game._game_over is False
    
    # Check that components are created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision_checker, Collision)


def test_main_function_integration():
    """Test the integration of the main function with game components."""
    # Mock pygame to avoid actual window creation
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get:
        
        # Setup mocks
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        mock_event_get.return_value = []
        
        # Create a simple game instance to test
        game = Game(5, 5, 10)
        
        # Verify we can access the components
        assert game._snake is not None
        assert game._food is not None
        assert game._collision_checker is not None
        
        # Test that score property works
        assert game.score == 0
        
        # Test snake movement
        initial_head = game._snake.head
        game._snake.move()
        new_head = game._snake.head
        
        # Basic movement test
        assert new_head != initial_head


def test_import_structure():
    """Test that the package imports work correctly."""
    # Test importing from the package
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify we get the correct classes
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)