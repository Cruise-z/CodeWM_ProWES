"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated correctly."""
    # Test that all required classes can be imported and instantiated
    try:
        # Test Game instantiation
        game = Game()
        assert isinstance(game, Game)
        
        # Test Snake instantiation
        snake = Snake()
        assert isinstance(snake, Snake)
        
        # Test Food instantiation
        food = Food()
        assert isinstance(food, Food)
        
        # Test Collision class (it's static, so we just verify it exists)
        assert hasattr(Collision, 'check_collision')
        assert hasattr(Collision, 'check_self_collision')
        assert hasattr(Collision, 'check_boundary_collision')
        assert hasattr(Collision, 'check_food_collision')
        
        # Test that the game can be run without exceptions
        result = game.run_game()
        assert isinstance(result, str)
        
        # Test that game state can be retrieved
        state = game.get_game_state()
        assert isinstance(state, dict)
        assert 'snake_segments' in state
        assert 'food_position' in state
        assert 'score' in state
        assert 'game_over' in state
        
        # Test that score property works
        assert isinstance(game.score, int)
        
        # Test that direction change works
        direction_result = game.change_snake_direction((0, 1))
        assert isinstance(direction_result, str)
        
        # Test that game reset works
        reset_result = game.reset_game()
        assert isinstance(reset_result, str)
        
        print("Runtime wiring test passed")
        return True
        
    except Exception as e:
        print(f"Runtime wiring test failed: {e}")
        return False


def test_core_rule_food_collision():
    """Test the core rule of food collision detection."""
    try:
        # Create a snake at position (5, 5) and food at (5, 5)
        snake = Snake([(5, 5)])
        food = Food(10, 10)
        food._position = (5, 5)  # Set food position directly for testing
        
        # Check if collision occurs
        collision_result = Collision.check_food_collision(snake, food)
        assert collision_result is True, "Snake head should collide with food at same position"
        
        # Create a snake at position (5, 5) and food at (6, 5)
        food._position = (6, 5)  # Move food to different position
        
        # Check if collision occurs
        collision_result = Collision.check_food_collision(snake, food)
        assert collision_result is False, "Snake head should not collide with food at different position"
        
        print("Core rule food collision test passed")
        return True
        
    except Exception as e:
        print(f"Core rule food collision test failed: {e}")
        return False


def test_main_function():
    """Test the main function from Main.py."""
    try:
        # Mock sys.exit to prevent actual exit
        with patch('sys.exit') as mock_exit:
            # Import main function
            from Main import main
            
            # Call main function
            result = main()
            
            # Verify result is a string
            assert isinstance(result, str)
            
            # Verify that sys.exit was called with appropriate code
            mock_exit.assert_called_once()
            
        print("Main function test passed")
        return True
        
    except Exception as e:
        print(f"Main function test failed: {e}")
        return False


def test_protocol_compliance():
    """Test that the protocol requirements are met."""
    try:
        # Verify that all required files are accessible
        # This is a basic check that imports work
        import python_snake_game
        import python_snake_game.game
        import python_snake_game.snake
        import python_snake_game.food
        import python_snake_game.collision
        
        # Verify that the package exports are correct
        from python_snake_game import Game, Snake, Food, Collision
        assert Game is not None
        assert Snake is not None
        assert Food is not None
        assert Collision is not None
        
        print("Protocol compliance test passed")
        return True
        
    except Exception as e:
        print(f"Protocol compliance test failed: {e}")
        return False


if __name__ == "__main__":
    # Run all tests
    tests = [
        test_runtime_wiring,
        test_core_rule_food_collision,
        test_main_function,
        test_protocol_compliance
    ]
    
    results = []
    for test in tests:
        try:
            result = test()
            results.append(result)
        except Exception as e:
            print(f"Test {test.__name__} failed with exception: {e}")
            results.append(False)
    
    # Print summary
    passed = sum(results)
    total = len(results)
    print(f"\nTests passed: {passed}/{total}")
    
    if passed == total:
        print("All protocol tests passed!")
        sys.exit(0)
    else:
        print("Some tests failed!")
        sys.exit(1)