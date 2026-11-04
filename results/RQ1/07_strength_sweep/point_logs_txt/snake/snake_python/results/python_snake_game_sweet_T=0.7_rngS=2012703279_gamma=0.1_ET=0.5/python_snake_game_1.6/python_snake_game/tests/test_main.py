"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the main components can be imported and instantiated correctly.
    
    This test ensures that the basic runtime wiring works as expected,
    verifying that all core modules can be imported and used together.
    """
    # Test that we can import and instantiate the main classes
    game = Game()
    assert game is not None
    
    # Verify that the game has required components
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    
    # Verify that components are of correct types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_core_rule_snake_movement():
    """
    Test a small core rule: snake movement logic.
    
    This test verifies that the snake moves correctly in a given direction
    and maintains proper body positioning.
    """
    # Create a simple snake
    initial_body = [(5, 5), (4, 5), (3, 5)]  # Three segments in a line
    snake = Snake(initial_body)
    
    # Verify initial state
    assert snake.head == (5, 5)
    assert snake.body == [(5, 5), (4, 5), (3, 5)]
    
    # Move snake right
    snake.change_direction(Direction.RIGHT)
    snake.move()
    
    # After moving right, head should be at (6, 5)
    # Body should shift accordingly
    assert snake.head == (6, 5)
    assert snake.body == [(6, 5), (5, 5), (4, 5)]


def test_core_rule_food_generation():
    """
    Test a small core rule: food generation logic.
    
    This test verifies that food can be generated at random positions
    within the grid boundaries.
    """
    # Create food in a 10x10 grid
    food = Food(10, 10)
    
    # Generate new food
    food.generate_food()
    
    # Check that food position is within grid bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_core_rule_collision_detection():
    """
    Test a small core rule: collision detection logic.
    
    This test verifies that collision detection works correctly for
    wall collisions and self-collisions.
    """
    # Create a collision detector for a 10x10 grid
    collision = Collision(10, 10)
    
    # Test wall collision - snake head at boundary
    wall_snake = Snake([(0, 5)])  # Head at left boundary
    assert collision.check_wall_collision(wall_snake) is True
    
    # Test no wall collision - snake head inside grid
    normal_snake = Snake([(5, 5)])  # Head in center
    assert collision.check_wall_collision(normal_snake) is False
    
    # Test self collision - snake collides with itself
    self_collision_snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with second segment
    assert collision.check_self_collision(self_collision_snake) is True
    
    # Test no self collision - snake doesn't collide with itself
    normal_snake = Snake([(5, 5), (4, 5), (3, 5)])
    assert collision.check_self_collision(normal_snake) is False


def test_main_function_runs_without_exception():
    """
    Test that the main function runs without throwing exceptions.
    
    This test ensures that the main entry point can be called
    without raising any unhandled exceptions.
    """
    # Mock pygame to avoid actual window creation
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.quit') as mock_quit, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events:
        
        # Setup mocks
        mock_init.return_value = None
        mock_display.return_value = None
        mock_quit.return_value = None
        mock_clock.return_value = None
        mock_events.return_value = [type('Event', (), {'type': 12})()]  # pygame.QUIT
        
        # Import main function
        from Main import main
        
        # Call main function - should not raise exception
        try:
            result = main()
            # Should return either None (success) or error string
            assert result is None or isinstance(result, str)
        except Exception as e:
            assert False, f"Main function raised exception: {e}"