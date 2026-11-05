"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, as required by the project protocol.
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
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    game = Game()
    assert game is not None
    assert isinstance(game, Game)
    
    snake = Snake([(0, 0)])
    assert snake is not None
    assert isinstance(snake, Snake)
    
    food = Food(10, 10)
    assert food is not None
    assert isinstance(food, Food)
    
    collision = Collision(10, 10)
    assert collision is not None
    assert isinstance(collision, Collision)


def test_core_rule_basic_movement():
    """Test a basic core rule: snake movement logic."""
    # Create a snake at initial position
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.body == initial_position
    assert snake.head == (5, 5)
    
    # Move the snake
    snake.move()
    
    # After one move, head should be at (6, 5) since default direction is right
    expected_head = (6, 5)
    assert snake.head == expected_head
    
    # Body should have one more segment at the head and one less at the tail
    expected_body = [(6, 5), (5, 5)]
    assert snake.body == expected_body


def test_core_rule_food_generation():
    """Test a basic core rule: food generation logic."""
    # Create food in a 10x10 grid
    food = Food(10, 10)
    
    # Verify initial food position is within bounds
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Position should have changed
    assert old_pos != new_pos


def test_core_rule_collision_detection():
    """Test a basic core rule: collision detection logic."""
    # Create a snake and food
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    
    # Create collision detector for 10x10 grid
    collision = Collision(10, 10)
    
    # Test wall collision - snake at edge
    snake_at_edge = Snake([(0, 5)])  # Head at left edge
    assert collision.check_wall_collision(snake_at_edge) == True
    
    # Test no wall collision - snake in center
    assert collision.check_wall_collision(snake) == False
    
    # Test self collision - snake colliding with itself (head at same position as body)
    snake_self_collision = Snake([(5, 5), (5, 5)])  # Head and body at same position
    assert collision.check_self_collision(snake_self_collision) == True
    
    # Test no self collision
    assert collision.check_self_collision(snake) == False
    
    # Test food collision
    food_at_snake_head = Food(10, 10)
    food_at_snake_head._position = (5, 5)  # Place food at snake head position
    assert collision.check_food_collision(snake, food_at_snake_head) == True
    
    # Test no food collision
    food_no_collision = Food(10, 10)
    food_no_collision._position = (0, 0)  # Place food away from snake head
    assert collision.check_food_collision(snake, food_no_collision) == False


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.is_game_over == False
    
    # Check default grid size
    assert game._grid_width == 20
    assert game._grid_height == 20


def test_game_update_state():
    """Test that the game update state works correctly."""
    game = Game()
    
    # Store initial state
    initial_score = game.score
    initial_snake_length = len(game.snake.body)
    
    # Update game state
    game._update_game_state()
    
    # Score should remain unchanged unless food was eaten
    assert game.score == initial_score
    
    # Snake should have moved (length unchanged unless food eaten)
    assert len(game.snake.body) == initial_snake_length


def test_main_function():
    """Test the main function from Main.py."""
    # We'll test this indirectly by mocking the system exit
    with patch('sys.exit') as mock_exit:
        # Import main function
        from Main import main
        
        # Call main function
        result = main()
        
        # Should return success
        assert result == "success"
        
        # Should have called sys.exit with 0 (success)
        mock_exit.assert_called_once_with(0)