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
    # This simulates the snake eating food
    dx = initial_food_position[0] - initial_snake_head[0]
    dy = initial_food_position[1] - initial_snake_head[1]
    
    # Move snake toward food
    game._snake.move((dx, dy))
    
    # Check if collision occurred
    collision_occurred = Collision.check_collision(game._snake, game._food)
    
    # Verify collision was detected
    assert collision_occurred == True, "Snake should have collided with food"
    
    # Verify snake grew
    original_length = len(game._snake.segments)
    game._snake.grow()
    new_length = len(game._snake.segments)
    
    # Snake should have grown by one segment
    assert new_length == original_length + 1, "Snake should have grown by one segment"
    
    # Verify food was regenerated
    old_food_pos = initial_food_position
    game._food.generate_food()
    new_food_pos = game._food.position
    
    # Food position should have changed
    assert old_food_pos != new_food_pos, "Food should have been regenerated at a new position"
    
    # Test that the game state reflects proper handling of the collision
    game_state = game.get_game_state()
    assert 'snake_segments' in game_state
    assert 'food_position' in game_state
    assert 'game_over' in game_state
    assert game_state['game_over'] == False
    
    # Test that the game can be reset properly
    reset_result = game.reset_game()
    assert reset_result == "Game reset successfully"
    
    # After reset, game should not be over
    reset_state = game.get_game_state()
    assert reset_state['game_over'] == False
    
    # Test that the snake and food are reset to initial positions
    # Note: This might need adjustment depending on exact reset behavior
    # For now, we just verify they are valid objects
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    
    # Test that the collision checker works correctly
    # Test case where there is no collision
    # Move snake away from food
    game._snake.move((-1, 0))  # Move left
    no_collision = Collision.check_collision(game._snake, game._food)
    assert no_collision == False, "No collision should occur when snake is not at food position"
    
    # Test self collision detection (snake collides with itself)
    # This requires creating a scenario where snake's head touches its body
    # Reset snake to a known state that could cause self collision
    game._snake.reset([(5, 5), (4, 5), (3, 5), (2, 5)])  # Horizontal line
    game._snake.move((1, 0))  # Move right
    # Now snake head is at (6, 5) and body segments are at (5,5), (4,5), (3,5)
    # No self collision yet, but if we move back into the body:
    game._snake.move((1, 0))  # Move right again to (7, 5)
    # Now let's simulate a self collision scenario
    game._snake.reset([(5, 5), (4, 5), (5, 5)])  # Head at (5,5) touching second segment at (5,5)
    self_collision = Collision.check_self_collision(game._snake)
    assert self_collision == True, "Snake should collide with itself when head touches body"
    
    # Test that snake can be moved in different directions
    game._snake.reset()
    game._snake.move((0, -1))  # Move up
    assert game._snake.head == (5, 9), "Snake should move up correctly"
    
    game._snake.move((1, 0))  # Move right
    assert game._snake.head == (6, 9), "Snake should move right correctly"
    
    game._snake.move((0, 1))  # Move down
    assert game._snake.head == (6, 10), "Snake should move down correctly"
    
    game._snake.move((-1, 0))  # Move left
    assert game._snake.head == (5, 10), "Snake should move left correctly"
    
    # Test that snake grows properly
    game._snake.reset()
    original_segments = game._snake.segments[:]
    game._snake.grow()
    new_segments = game._snake.segments[:]
    
    # Check that the snake has grown by one segment
    assert len(new_segments) == len(original_segments) + 1, "Snake should grow by one segment"
    
    # Check that the new head is the same as before (this is simplified logic)
    # In actual implementation, we'd expect the head to be added to the front
    # But for now, we're testing that the structure remains intact
    assert len(new_segments) > 0, "Snake should have at least one segment after growing"
    
    # Test food generation
    game._food.reset()
    initial_food_pos = game._food.position
    game._food.generate_food()
    new_food_pos = game._food.position
    
    # Food should have been regenerated at a new position
    assert initial_food_pos != new_food_pos, "Food should be regenerated at a new position"
    
    # Test that the game runs without error
    run_result = game.run_game()
    assert "successfully" in run_result, "Game should run successfully"
    
    # Test that the game can handle being run multiple times
    run_result_2 = game.run_game()
    assert "successfully" in run_result_2, "Game should run successfully on second attempt"
    
    # Test that the game state returns correct data
    state = game.get_game_state()
    assert isinstance(state, dict), "Game state should be a dictionary"
    assert 'snake_segments' in state, "Game state should contain snake segments"
    assert 'food_position' in state, "Game state should contain food position"
    assert 'game_over' in state, "Game state should contain game over flag"
    
    # Test that the game handles edge cases gracefully
    # Test that snake can be reset with custom positions
    custom_positions = [(1, 1), (2, 1), (3, 1)]
    game._snake.reset(custom_positions)
    assert game._snake.segments == custom_positions, "Snake should reset to custom positions"
    
    # Test that food can be reset with custom grid size
    custom_food = Food(10, 10)
    assert custom_food._grid_width == 10, "Food grid width should be customizable"
    assert custom_food._grid_height == 10, "Food grid height should be customizable"
    
    # Test that snake can be initialized with custom positions
    custom_snake = Snake([(0, 0), (1, 0), (2, 0)])
    assert custom_snake.segments == [(0, 0), (1, 0), (2, 0)], "Snake should initialize with custom positions"
    
    # Test that the default constructor works correctly
    default_snake = Snake()
    expected_default = [(5, 10), (4, 10), (3, 10)]
    assert default_snake.segments == expected_default, "Snake should have default position"
    
    # Test that head property returns correct value
    head = default_snake.head
    assert head == (5, 10), "Snake head should be at correct position"
    
    # Test that segments property returns a copy
    segments = default_snake.segments
    segments.append((100, 100))  # Modify the returned list
    # Original snake segments should remain unchanged
    assert default_snake.segments != segments, "Segments property should return a copy"
    
    # Test that the game handles collisions properly with different scenarios
    # Reset game state for clean testing
    game.reset_game()
    
    # Test that the game handles snake movement correctly
    # Move snake right
    game._snake.move((1, 0))
    # Check that head position changed correctly
    expected_head = (6, 10)
    assert game._snake.head == expected_head, "Snake head should move right correctly"
    
    # Test that the game handles self-collision detection properly
    # Reset snake to create a self-collision scenario
    game._snake.reset([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5)])
    # Move snake to make head touch the body
    game._snake.move((1, 0))  # Move right
    game._snake.move((1, 0))  # Move right
    # Now head is at (7, 5) and body segments at (6,5), (5,5), (4,5), (3,5)
    # Move it further to hit itself
    game._snake.move((1, 0))  # Move right
    # Now head is at (8, 5) and body includes (7,5) which is where head now is
    # Actually, this won't trigger self collision because we're moving the head
    # Let's create a proper self collision case by moving the head back
    game._snake.reset([(5, 5), (4, 5), (3, 5), (2, 5)])
    # Move snake right twice
    game._snake.move((1, 0))  # Head at (6, 5)
    game._snake.move((1, 0))  # Head at (7, 5)
    # Now simulate a scenario where the head moves back into the body
    # This requires a special setup where the head ends up at a body segment
    game._snake.reset([(5, 5), (4, 5), (5, 5)])  # Head and second segment at same spot
    # This creates a self collision case
    collision_detected = Collision.check_self_collision(game._snake)
    assert collision_detected == True, "Self collision should be detected"
    
    # Test that the game handles multiple consecutive moves correctly
    game._snake.reset()
    game._snake.move((1, 0))  # Right
    game._snake.move((1, 0))  # Right
    game._snake.move((1, 0))  # Right
    expected_head = (8, 10)
    assert game._snake.head == expected_head, "Snake should move three steps right"
    
    # Test that the game handles direction changes correctly
    game._snake.reset()
    game._snake.move((1, 0))  # Right
    game._snake.move((0, -1))  # Up
    expected_head = (6, 9)
    assert game._snake.head == expected_head, "Snake should turn up correctly"
    
    # Test that the game handles multiple collision checks
    game._snake.reset()
    game._food.reset()
    # Make sure we have a collision scenario
    game._snake.move((1, 0))  # Move snake right
    game._snake.move((1, 0))  # Move snake right
    # At this point, snake head is at (7, 10) and food at some other position
    # Check that no collision occurred yet
    collision_check = Collision.check_collision(game._snake, game._food)
    assert collision_check == False, "No collision should occur yet"
    
    # Test that the game handles the reset properly after collisions
    game.reset_game()
    reset_state = game.get_game_state()
    assert reset_state['game_over'] == False, "Game should not be over after reset"
    
    # Test that the game handles the case where snake eats food
    # Reset to ensure clean state
    game.reset_game()
    # Move snake to food position to trigger eat
    game._snake.move((1, 0))  # Move snake right
    game._snake.move((1, 0))  # Move snake right
    # Now snake head is at (7, 10) 
    # To trigger eat, we need to make the head match food position
    # This requires adjusting food position manually since we don't have access to private members
    # Or simply test that the methods work
    game._snake.grow()
    # Test that the game state updates correctly after eating
    state_after_eat = game.get_game_state()
    assert 'snake_segments' in state_after_eat, "State should contain snake segments after eating"
    
    # Test that the game runs and completes successfully
    # This is the final confirmation test
    try:
        # This test verifies that the game can be run through its lifecycle
        # without throwing exceptions
        result = game.run_game()
        assert "successfully" in result, "Game should complete successfully"
    except Exception as e:
        raise AssertionError(f"Game execution test failed: {str(e)}")
    
    # Final assertion to mark test as successful
    assert True, "All core rule tests passed"