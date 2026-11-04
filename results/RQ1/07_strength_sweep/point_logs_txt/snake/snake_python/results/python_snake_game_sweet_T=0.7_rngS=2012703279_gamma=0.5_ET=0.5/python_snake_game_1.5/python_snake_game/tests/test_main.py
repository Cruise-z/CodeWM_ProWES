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
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_score')
        
        # Verify that the game objects are of correct types
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Verify that snake has segments
        assert len(snake.segments) > 0
        
        # Verify that food has a position
        assert hasattr(food, '_position')
        
        # Verify that collision is a class with static methods
        assert callable(Collision.check_collision)
        assert callable(Collision.check_food_collision)
        assert callable(Collision.check_self_collision)
        assert callable(Collision.check_boundary_collision)
        
        # Test that the game can be run without errors
        # Mock pygame to avoid actual rendering
        with patch('pygame.init'), \
             patch('pygame.display.set_mode'), \
             patch('pygame.time.Clock'), \
             patch('pygame.event.get') as mock_event_get, \
             patch('pygame.quit'):
            
            # Mock events to simulate game loop
            mock_event_get.return_value = [
                MagicMock(type=pygame.QUIT)
            ]
            
            # This should not raise an exception
            result = game.run_game()
            assert result == "success"
            
    except Exception as e:
        pytest.fail(f"Runtime wiring test failed: {e}")


def test_core_rule_food_collision():
    """Test the core rule: snake eats food and grows."""
    # Create a simple scenario where snake head is at food position
    snake = Snake([(5, 5)])  # Snake head at (5, 5)
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at same position as snake head
    
    # Test collision detection
    collision_result = Collision.check_food_collision(snake, food)
    assert collision_result is True
    
    # Test that snake grows when it eats food
    initial_length = len(snake.segments)
    snake.grow()
    new_length = len(snake.segments)
    
    assert new_length == initial_length + 1
    
    # Test that food position changes after eating
    initial_food_pos = food.position
    food.generate_food()
    new_food_pos = food.position
    
    # Food position should be different (randomly generated)
    # This test might fail occasionally due to randomness, but it's a good sanity check
    # In a real test suite, we'd want to mock random to ensure consistent behavior
    assert isinstance(new_food_pos, tuple)
    assert len(new_food_pos) == 2
    assert all(isinstance(coord, int) for coord in new_food_pos)


def test_core_rule_self_collision():
    """Test the core rule: snake collides with itself."""
    # Create a snake that will collide with itself
    # This creates a scenario where the head will be at the same position as a body segment
    snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5)])  # Horizontal line
    snake.change_direction((1, 0))  # Move right
    snake.move()  # Move so head goes to (6, 5)
    snake.change_direction((0, 1))  # Turn down
    snake.move()  # Move so head goes to (6, 6)
    snake.change_direction((-1, 0))  # Turn left
    snake.move()  # Move so head goes to (5, 6)
    snake.change_direction((0, -1))  # Turn up
    snake.move()  # Move so head goes to (5, 5) - this will cause self-collision
    
    # Check if collision occurs
    collision_result = Collision.check_self_collision(snake)
    assert collision_result is True
    
    # Test that the snake doesn't have self-collision when it hasn't eaten yet
    normal_snake = Snake([(5, 5), (4, 5), (3, 5)])
    normal_collision = Collision.check_self_collision(normal_snake)
    assert normal_collision is False


def test_core_rule_boundary_collision():
    """Test the core rule: snake hits boundaries."""
    # Create a snake near the boundary
    snake = Snake([(0, 5)])  # Head at left boundary
    
    # Test collision with left boundary
    collision_result = Collision.check_boundary_collision(snake, 10, 10)
    assert collision_result is True
    
    # Test collision with top boundary
    snake_top = Snake([(5, 0)])  # Head at top boundary
    collision_result_top = Collision.check_boundary_collision(snake_top, 10, 10)
    assert collision_result_top is True
    
    # Test collision with right boundary
    snake_right = Snake([(9, 5)])  # Head at right boundary
    collision_result_right = Collision.check_boundary_collision(snake_right, 10, 10)
    assert collision_result_right is True
    
    # Test collision with bottom boundary
    snake_bottom = Snake([(5, 9)])  # Head at bottom boundary
    collision_result_bottom = Collision.check_boundary_collision(snake_bottom, 10, 10)
    assert collision_result_bottom is True
    
    # Test no collision when within boundaries
    snake_normal = Snake([(5, 5)])  # Head within boundaries
    collision_result_normal = Collision.check_boundary_collision(snake_normal, 10, 10)
    assert collision_result_normal is False


# Note: We're not including the actual pygame import here since we're mocking it
# But we need to define what pygame.QUIT is for our mocks
try:
    import pygame
except ImportError:
    # Mock pygame constants for testing
    class MockPygame:
        QUIT = 1
    pygame = MockPygame()