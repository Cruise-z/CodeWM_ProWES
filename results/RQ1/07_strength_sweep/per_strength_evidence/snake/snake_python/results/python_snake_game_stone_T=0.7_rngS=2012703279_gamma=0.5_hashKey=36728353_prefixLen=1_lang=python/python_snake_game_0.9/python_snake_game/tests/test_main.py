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
        game = Game(grid_width=10, grid_height=10, cell_size=20, game_speed=5)
        
        # Test Snake instantiation
        snake = Snake(initial_position=(5, 5))
        
        # Test Food instantiation
        food = Food(grid_width=10, grid_height=10)
        
        # Test Collision class (static methods)
        assert hasattr(Collision, 'check_wall_collision')
        assert hasattr(Collision, 'check_self_collision')
        assert hasattr(Collision, 'check_food_collision')
        
        # Verify game components are properly initialized
        assert game.score == 0
        assert len(snake.body) == 1
        assert snake.head == (5, 5)
        assert food.position is not None
        
        print("Runtime wiring test passed")
    except Exception as e:
        print(f"Runtime wiring test failed: {e}")
        raise


def test_core_rule_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at position (1, 1)
    snake = Snake(initial_position=(1, 1))
    
    # Test initial state
    assert snake.head == (1, 1)
    assert snake.direction == "RIGHT"
    assert len(snake.body) == 1
    
    # Move the snake
    snake.move()
    
    # After one move, head should be at (2, 1) since default direction is RIGHT
    assert snake.head == (2, 1)
    assert len(snake.body) == 1  # No growth yet
    
    # Change direction and move again
    snake.change_direction("UP")
    snake.move()
    
    # Head should now be at (2, 0)
    assert snake.head == (2, 0)
    
    # Test growth
    snake.grow()
    snake.move()
    
    # Should have grown by one segment
    assert len(snake.body) == 2
    assert snake.head == (2, -1)  # Moved up one more
    
    print("Core rule snake movement test passed")


def test_core_rule_food_generation():
    """Test food generation functionality."""
    # Create food in a 5x5 grid
    food = Food(grid_width=5, grid_height=5)
    
    # Position should be within grid bounds
    pos = food.position
    assert 0 <= pos[0] < 5
    assert 0 <= pos[1] < 5
    
    # Generate new food
    old_pos = food.position
    food.generate_food()
    
    # New position should be different (very likely)
    new_pos = food.position
    assert 0 <= new_pos[0] < 5
    assert 0 <= new_pos[1] < 5
    assert old_pos != new_pos or (old_pos[0] == 0 and old_pos[1] == 0 and new_pos[0] == 4 and new_pos[1] == 4)
    
    print("Core rule food generation test passed")


def test_core_rule_collision_detection():
    """Test collision detection functionality."""
    # Test wall collision
    snake = Snake(initial_position=(0, 0))
    snake.change_direction("LEFT")  # Try to go left from (0,0)
    snake.move()
    
    # Should collide with left wall
    result = Collision.check_wall_collision(snake, 5, 5)
    assert result is True
    
    # Test self collision - create a snake that will collide with itself
    snake2 = Snake(initial_position=(2, 2))
    snake2.change_direction("UP")
    snake2.move()  # Now at (2, 1)
    snake2.change_direction("LEFT")
    snake2.move()  # Now at (1, 1)
    snake2.change_direction("DOWN")
    snake2.move()  # Now at (1, 2)
    snake2.change_direction("RIGHT")
    snake2.move()  # Now at (2, 2) - this will cause self collision
    
    # Check if self collision is detected
    result = Collision.check_self_collision(snake2)
    assert result is True
    
    # Test food collision
    snake3 = Snake(initial_position=(0, 0))
    food = Food(grid_width=5, grid_height=5)
    food._position = (0, 0)  # Place food at snake's head
    
    result = Collision.check_food_collision(snake3, food)
    assert result is True
    
    print("Core rule collision detection test passed")


def test_main_function_integration():
    """Integration test for the main function's runtime behavior."""
    # Mock pygame to avoid actual window creation
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Mock events to simulate game exit
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Create a game instance
        game = Game(grid_width=5, grid_height=5, cell_size=10, game_speed=1)
        
        # Mock the render method to avoid drawing
        with patch.object(game, '_render'):
            # Mock the update method to prevent actual game logic
            with patch.object(game, '_update'):
                # Call run_game - this should not crash
                result = game.run_game()
                
                # Should return game over message
                assert result is not None
                assert "Game Over!" in result
                assert "Final Score:" in result
                
                print("Main function integration test passed")


if __name__ == "__main__":
    # Run all tests
    test_runtime_wiring()
    test_core_rule_snake_movement()
    test_core_rule_food_generation()
    test_core_rule_collision_detection()
    test_main_function_integration()
    print("All tests passed!")