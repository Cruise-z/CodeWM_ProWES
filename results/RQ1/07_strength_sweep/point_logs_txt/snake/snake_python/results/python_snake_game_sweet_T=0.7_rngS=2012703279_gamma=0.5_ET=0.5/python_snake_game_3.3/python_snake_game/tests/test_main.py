"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    try:
        # Test Game instantiation
        game = Game()
        
        # Test Snake instantiation
        snake = Snake()
        
        # Test Food instantiation
        food = Food()
        
        # Test Collision class (static methods)
        assert hasattr(Collision, 'check_collision')
        assert hasattr(Collision, 'check_self_collision')
        
        # Verify that the game has the expected attributes
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_game_over')
        
        # Verify that the snake has the expected attributes
        assert hasattr(snake, '_segments')
        assert hasattr(snake, '_direction')
        
        # Verify that the food has the expected attributes
        assert hasattr(food, '_position')
        assert hasattr(food, '_grid_width')
        assert hasattr(food, '_grid_height')
        
        # Test basic method calls don't raise exceptions
        game.get_game_state()
        game.reset_game()
        
        # Test snake methods
        snake.move((1, 0))
        snake.grow()
        snake.reset()
        
        # Test food methods
        food.generate_food()
        food.reset()
        
        # Test collision methods
        Collision.check_collision(snake, food)
        Collision.check_self_collision(snake)
        
        # If we reach here, all tests passed
        assert True
        
    except Exception as e:
        # Re-raise any exception with more context
        raise AssertionError(f"Runtime wiring test failed: {str(e)}")


def test_core_rule_single_collision():
    """Test one small core rule: snake collision with food."""
    # Create a game instance
    game = Game()
    
    # Get initial snake and food positions
    initial_snake_head = game._snake.head
    initial_food_position = game._food.position
    
    # Move snake to food position to trigger collision
    # This simulates the snake moving towards the food
    dx = initial_food_position[0] - initial_snake_head[0]
    dy = initial_food_position[1] - initial_snake_head[1]
    
    # Move snake towards food
    game._snake.move((dx, dy))
    
    # Check if collision occurred
    collision_detected = Collision.check_collision(game._snake, game._food)
    
    # Since we moved the snake directly to the food position,
    # a collision should be detected
    assert collision_detected == True, "Expected collision between snake and food"
    
    # Check that snake grew after collision
    initial_length = len(game._snake.segments)
    game._snake.grow()
    new_length = len(game._snake.segments)
    
    # Snake should have grown by one segment
    assert new_length == initial_length + 1, "Snake should have grown by one segment"
    
    # Check that food was regenerated
    original_food_pos = initial_food_position
    game._food.generate_food()
    new_food_pos = game._food.position
    
    # Food position should have changed
    assert new_food_pos != original_food_pos, "Food should have been regenerated at a new position"
    
    # Test that collision works correctly when no collision occurs
    # Reset game state for this test
    game.reset_game()
    
    # Move snake away from food
    game._snake.move((-1, 0))  # Move left
    
    # Check if collision occurred
    collision_detected = Collision.check_collision(game._snake, game._food)
    
    # No collision should occur since snake moved away
    assert collision_detected == False, "No collision expected when snake moves away from food"
    
    # Test self-collision detection
    # Create a snake that will collide with itself
    # This requires creating a custom snake with overlapping segments
    overlapping_snake = Snake([(5, 10), (4, 10), (3, 10), (4, 10)])  # Head overlaps body
    
    # Check if self-collision occurs
    self_collision_detected = Collision.check_self_collision(overlapping_snake)
    
    # Self-collision should be detected
    assert self_collision_detected == True, "Self-collision should be detected when snake head overlaps body"
    
    # Test that normal snake doesn't collide with itself
    normal_snake = Snake([(5, 10), (4, 10), (3, 10)])
    normal_self_collision = Collision.check_self_collision(normal_snake)
    
    # Normal snake should not collide with itself
    assert normal_self_collision == False, "Normal snake should not collide with itself"
    
    # Test that the game's run_game method works
    game_state = game.run_game()
    assert isinstance(game_state, str), "run_game should return a string status message"
    
    # Test that get_game_state returns correct data structure
    state = game.get_game_state()
    assert isinstance(state, dict), "get_game_state should return a dictionary"
    assert "snake_segments" in state
    assert "food_position" in state
    assert "game_over" in state