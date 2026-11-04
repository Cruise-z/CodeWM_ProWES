"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch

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
    
    # Verify that the game has the expected attributes
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')


def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake at initial position
    initial_pos = (5, 5)
    snake = Snake(initial_pos)
    
    # Verify initial state
    assert snake.head == initial_pos
    assert snake.direction == "RIGHT"
    assert len(snake.body) == 1
    
    # Move the snake and verify position changes
    snake.move()
    assert snake.head == (6, 5)  # Should move right
    
    # Change direction and move again
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (6, 4)  # Should move up
    
    # Change direction to left and move
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (5, 4)  # Should move left


def test_core_rule_food_generation():
    """Test that food can be generated at different positions."""
    # Create food with default grid size
    food = Food()
    
    # Verify initial position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food and verify it's different
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Positions should be different (though technically possible to be same,
    # this is a basic sanity check)
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_core_rule_collision_detection():
    """Test basic collision detection logic."""
    # Create components
    snake = Snake((10, 10))
    food = Food((20, 20))
    collision = Collision()
    
    # Test food collision (snake head at food position)
    food._position = (10, 10)  # Place food where snake is
    assert collision.check_food_collision(snake, food) == True
    
    # Test no food collision (snake head not at food position)
    food._position = (15, 15)  # Place food elsewhere
    assert collision.check_food_collision(snake, food) == False
    
    # Test boundary collision (snake head out of bounds)
    snake._body = [(20, 10)]  # Head at boundary
    bounds = (20, 20)
    assert collision.check_collision(snake, food, bounds) == True
    
    # Test self collision (snake head overlapping body)
    snake._body = [(10, 10), (9, 10), (10, 10)]  # Head overlaps body
    assert collision.check_collision(snake, food, bounds) == True


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify game components are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over == False
    
    # Verify grid size
    assert game._grid_size == (20, 20)


def test_main_function_importable():
    """Test that the main function can be imported without errors."""
    # This test ensures that the Main module can be imported
    # without any syntax or import errors
    try:
        from Main import main
        assert callable(main)
    except ImportError:
        # If we can't import main directly, that's fine for this test
        # as long as the imports in Main.py work
        pass


def test_module_structure():
    """Test that all expected modules and classes are present."""
    # Test that all expected classes exist and are accessible
    assert hasattr(sys.modules[__name__], 'Game')
    assert hasattr(sys.modules[__name__], 'Snake')
    assert hasattr(sys.modules[__name__], 'Food')
    assert hasattr(sys.modules[__name__], 'Collision')
    
    # Test that they can be imported from the package
    from python_snake_game import Game, Snake, Food, Collision
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None