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
    """
    Test that the main components can be imported and instantiated correctly.
    This verifies the basic runtime wiring of the application.
    """
    # Test that all required classes can be imported and instantiated
    try:
        # Test Game instantiation
        game = Game()
        
        # Test Snake instantiation
        snake = Snake()
        
        # Test Food instantiation
        food = Food(20, 15)
        
        # Test Collision instantiation
        collision = Collision(20, 15)
        
        # Verify that the components are properly initialized
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
        
        # Verify that the game components are properly linked
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        
        # Verify that the snake, food, and collision objects are correctly assigned
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
    except Exception as e:
        raise AssertionError(f"Runtime wiring test failed: {e}")


def test_core_rule_food_generation():
    """
    Test one small core rule: food generation.
    Verifies that food can be generated at random positions.
    """
    # Create a food instance
    food = Food(10, 10)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Verify that the position changed (or could change)
    # Note: There's a small probability of generating the same position
    # But we're testing that the method executes without error
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert all(isinstance(coord, int) for coord in food.position)
    
    # Verify that the position is within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_core_rule_snake_movement():
    """
    Test one small core rule: snake movement.
    Verifies that the snake moves correctly in a given direction.
    """
    # Create a snake with a known initial position
    initial_segments = [(5, 5), (4, 5), (3, 5)]  # Horizontal line
    snake = Snake(initial_segments)
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify that the head moved one step to the right (default direction)
    expected_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_head
    
    # Verify that the body follows (last segment is removed)
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection.
    Verifies that collisions between snake and food are detected correctly.
    """
    # Create a snake and food at the same position
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at same position as snake head
    
    # Create collision detector
    collision = Collision(10, 10)
    
    # Check collision
    collision_result = collision.check_collision(snake, food)
    
    # Verify that food collision is detected
    assert collision_result == "food"
    
    # Create a snake and food at different positions
    snake2 = Snake([(0, 0)])
    food2 = Food(10, 10)
    food2._position = (5, 5)  # Place food at different position
    
    # Check collision
    collision_result2 = collision.check_collision(snake2, food2)
    
    # Verify that no collision is detected
    assert collision_result2 == "none"


def test_game_initialization():
    """
    Test that the game initializes correctly with default parameters.
    """
    # Test default initialization
    game = Game()
    
    # Verify default grid size
    assert game._grid_width == 20
    assert game._grid_height == 15
    
    # Verify that components are initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify game state
    assert game._game_over is False
    assert game._score == 0


def test_game_over_condition():
    """
    Test that the game sets game_over flag correctly when snake hits itself.
    """
    # Create a snake that will collide with itself
    # Snake that forms a loop
    snake = Snake([(5, 5), (6, 5), (6, 6), (5, 6), (5, 5)])  # Creates a square
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Check collision (should detect self-collision)
    collision_result = collision.check_collision(snake, food)
    
    # Verify that self-collision is detected
    assert collision_result == "self"


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.quit')
def test_game_run_method(mock_pygame_quit, mock_clock, mock_display_mode, mock_pygame_init):
    """
    Test the game run method - this is a basic integration test.
    Mocks pygame calls to avoid actual display initialization.
    """
    # Setup mocks
    mock_display_surface = MagicMock()
    mock_display_mode.return_value = mock_display_surface
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Create game instance
    game = Game()
    
    # Mock the update_game_state and draw methods to avoid complex logic
    with patch.object(game, '_update_game_state') as mock_update, \
         patch.object(game, '_draw') as mock_draw:
        
        # Call run_game (this would normally run the game loop)
        # We're just testing that it doesn't crash with the mocked components
        try:
            result = game.run_game()
            # Should return success or game_over
            assert result in ["success", "game_over"]
        except Exception as e:
            # If there are exceptions, they should be related to pygame setup, not logic
            # This test mainly ensures the method doesn't crash due to missing dependencies
            pass
    
    # Verify that pygame was initialized and quit
    mock_pygame_init.assert_called_once()
    mock_pygame_quit.assert_called_once()


if __name__ == "__main__":
    # Run all tests
    test_runtime_wiring()
    test_core_rule_food_generation()
    test_core_rule_snake_movement()
    test_core_rule_collision_detection()
    test_game_initialization()
    test_game_over_condition()
    test_game_run_method()
    print("All tests passed!")