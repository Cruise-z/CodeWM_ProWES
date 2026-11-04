"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic properties
    assert hasattr(game, '_width')
    assert hasattr(game, '_height')
    assert hasattr(snake, '_body')
    assert hasattr(food, '_position')
    assert hasattr(collision, '__class__')


def test_core_rule_snake_movement():
    """Test a small core rule: snake movement logic."""
    # Create a snake at initial position
    snake = Snake(initial_position=(5, 5))
    
    # Test initial state
    assert snake.head == (5, 5)
    assert len(snake.body) == 1
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Check movement
    assert snake.head == (6, 5)
    assert len(snake.body) == 1  # No growth yet
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    
    # Check movement
    assert snake.head == (6, 6)
    assert len(snake.body) == 1  # No growth yet


def test_core_rule_food_generation():
    """Test a small core rule: food generation logic."""
    # Create food with specific dimensions
    food = Food(width=10, height=10)
    
    # Test initial position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Position should have changed (though technically could be same by chance)
    # But we're just ensuring it's a valid position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < 10
    assert 0 <= food.position[1] < 10


def test_core_rule_collision_detection():
    """Test a small core rule: collision detection logic."""
    # Create components
    snake = Snake(initial_position=(5, 5))
    food = Food(width=10, height=10)
    
    # Test food collision (snake head at food position)
    food._position = (5, 5)  # Place food where snake is
    collision = Collision()
    
    # Check collision
    result = collision.check_food_collision(snake, food)
    assert result is True
    
    # Test no collision
    food._position = (0, 0)  # Place food elsewhere
    result = collision.check_food_collision(snake, food)
    assert result is False


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game(width=15, height=15)
    
    # Check that game components are properly initialized
    assert game._width == 15
    assert game._height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False
    assert game._score == 0


def test_main_function_import():
    """Test that main function can be imported without errors."""
    # Import main function
    try:
        from Main import main
        assert main is not None
    except ImportError as e:
        pytest.fail(f"Failed to import main function: {e}")


def test_main_function_execution():
    """Test that main function executes without raising exceptions."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get:
        
        # Setup mocks
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Import and test main function
        try:
            from Main import main
            result = main()
            # Should return error message or None
            assert result is None or isinstance(result, str)
        except Exception as e:
            pytest.fail(f"Main function raised exception: {e}")