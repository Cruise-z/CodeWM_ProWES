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
    try:
        # Test Game instantiation
        game = Game()
        
        # Test Snake instantiation
        snake = Snake()
        
        # Test Food instantiation
        food = Food(20, 15)
        
        # Test Collision instantiation
        collision = Collision()
        
        # Verify basic properties
        assert game.score == 0
        assert len(snake.body) == 1
        assert snake.head == (10, 10)
        assert isinstance(food.position, tuple)
        assert len(food.position) == 2
        
        # Verify that the classes are properly linked
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        
    except Exception as e:
        raise AssertionError(f"Runtime wiring test failed: {e}")


def test_core_rule_snake_growth():
    """Test the core rule: snake grows when it eats food."""
    # Create a snake at a known position
    snake = Snake((5, 5))
    
    # Create food at the same position as snake head
    food = Food(10, 10)
    food._position = snake.head  # Force food to be at snake head position
    
    # Mock the collision check to simulate eating food
    with patch.object(Collision, 'check_snake_food_collision', return_value=True):
        # Initially snake should have 1 segment
        initial_body_length = len(snake.body)
        
        # Grow the snake (simulating eating food)
        snake.grow()
        
        # After growing, snake should have 2 segments
        assert len(snake.body) == initial_body_length + 1
        
        # Move the snake to trigger the growth
        snake.move()
        
        # After moving, snake should still have 2 segments due to pending growth
        assert len(snake.body) == initial_body_length + 1
        
        # Move again to consume the pending growth
        snake.move()
        
        # After consuming growth, snake should still have 2 segments
        assert len(snake.body) == initial_body_length + 1


def test_core_rule_collision_detection():
    """Test the core rule: collision detection works correctly."""
    # Create a snake at a known position
    snake = Snake((5, 5))
    
    # Create food at a different position
    food = Food(10, 10)
    food._position = (7, 7)
    
    # Create collision detector
    collision = Collision()
    
    # Test normal case - no collision
    bounds = (10, 10)
    result = collision.check_collision(snake, food, bounds)
    assert result == False
    
    # Test food collision case
    food._position = snake.head  # Put food where snake head is
    result = collision.check_snake_food_collision(snake, food)
    assert result == True
    
    # Test boundary collision case
    snake_boundary = Snake((-1, 5))  # Head outside left boundary
    result = collision.check_collision(snake_boundary, food, bounds)
    assert result == True
    
    # Test self collision case
    snake_self = Snake((5, 5))
    snake_self.grow()  # Add a segment
    snake_self.move()  # Move to make head collide with body
    result = collision.check_collision(snake_self, food, bounds)
    assert result == True


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    try:
        game = Game(20, 15)
        
        # Verify grid dimensions
        assert game._grid_width == 20
        assert game._grid_height == 15
        
        # Verify components are initialized
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Verify score starts at zero
        assert game.score == 0
        
        # Verify game over flag is False initially
        assert game._game_over == False
        
        # Verify pygame is initialized (we can't fully test this without display)
        # But we can verify the attributes are set
        assert hasattr(game, '_screen')
        assert hasattr(game, '_clock')
        
    except Exception as e:
        raise AssertionError(f"Game initialization test failed: {e}")


def test_headless_functionality():
    """Test that core functionality works without pygame."""
    # Test that snake movement works without pygame
    snake = Snake((5, 5))
    
    # Move snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify head moved correctly
    assert snake.head == (6, 5)
    
    # Test that food generation works
    food = Food(10, 10)
    initial_pos = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (randomly generated)
    # We're just checking it's still a valid tuple
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < 10
    assert 0 <= food.position[1] < 10


if __name__ == "__main__":
    # Run all tests
    try:
        test_runtime_wiring()
        print("✓ Runtime wiring test passed")
        
        test_core_rule_snake_growth()
        print("✓ Snake growth test passed")
        
        test_core_rule_collision_detection()
        print("✓ Collision detection test passed")
        
        test_game_initialization()
        print("✓ Game initialization test passed")
        
        test_headless_functionality()
        print("✓ Headless functionality test passed")
        
        print("\nAll tests passed!")
        sys.exit(0)
        
    except Exception as e:
        print(f"✗ Test failed: {e}")
        sys.exit(1)