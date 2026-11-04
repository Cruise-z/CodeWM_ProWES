"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_game_initialization():
    """Test that the game initializes correctly with given parameters."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird is not None
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True


def test_bird_initialization_and_reset():
    """Test bird initialization and reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Check initial bird state
    bird = game.bird
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    
    # Test reset
    original_x, original_y = bird.x, bird.y
    bird.reset(200, 400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that the bird flaps correctly."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    
    # Store initial velocity
    initial_vy = bird.vy
    
    # Flap
    game.flap()
    
    # Check that velocity changed
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that gravity is applied correctly to the bird."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    
    # Set initial velocity
    bird.vy = 2.0
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Check that velocity increased due to gravity
    assert bird.vy == 2.0 + 0.5


def test_bird_update_position():
    """Test that the bird's position updates correctly."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    
    # Set initial position and velocity
    bird.x = 100
    bird.y = 200
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    
    # Check that position changed according to velocity
    assert bird.x == 100
    assert bird.y == 205


def test_pipe_creation_and_movement():
    """Test pipe creation and horizontal movement."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Create a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Check pipe properties
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Move the pipe
    pipe.move(-3.0)
    
    # Check that pipe moved horizontally
    assert pipe.x == 197


def test_pipe_gap_bounds():
    """Test calculation of pipe gap bounds."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Create a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Calculate gap bounds
    gap_top, gap_bottom = pipe.gap_bounds()
    
    # Check gap bounds
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test calculation of pipe body regions."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Create a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Calculate body regions
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Check upper rect (from top to gap_top)
    expected_upper_rect = (200, 0, 250, 175)
    assert upper_rect == expected_upper_rect
    
    # Check lower rect (from gap_bottom to bottom)
    expected_lower_rect = (200, 425, 250, 600)
    assert lower_rect == expected_lower_rect


def test_collision_boundary():
    """Test boundary collision detection."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Test collision with bottom
    game.bird.y = 610
    assert game.bird.bounds()[3] > game.world_height
    assert game.bird.hits_boundary(game.world_height) is True
    
    # Test collision with top
    game.bird.y = -10
    assert game.bird.bounds()[1] < 0
    assert game.bird.hits_boundary(game.world_height) is True
    
    # Test no collision
    game.bird.y = 300
    assert game.bird.hits_boundary(game.world_height) is False


def test_collision_pipe():
    """Test pipe collision detection."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Create a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Test collision with upper pipe
    game.bird.x = 225
    game.bird.y = 150
    assert game.bird.hits_pipe(pipe, game.world_height) is True
    
    # Test collision with lower pipe
    game.bird.y = 450
    assert game.bird.hits_pipe(pipe, game.world_height) is True
    
    # Test no collision
    game.bird.y = 300
    assert game.bird.hits_pipe(pipe, game.world_height) is False


def test_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Create a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move pipe so bird would pass it
    pipe.x = 100
    
    # Position bird to the right of the pipe
    game.bird.x = 250
    
    # Step to trigger scoring
    game.step()
    
    # Check that score was incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_over_collision():
    """Test game over when bird collides with something."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Make bird hit bottom
    game.bird.y = 610
    
    # Step to trigger collision check
    game.step()
    
    # Check that game is over and bird is marked as collided
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_completion():
    """Test game completion when no active pipes and configured."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Make bird pass the pipe
    game.bird.x = 250
    game.step()
    
    # Move all pipes off screen
    for p in game.pipes:
        p.x = -100
    
    # Step to trigger completion check
    game.step()
    
    # Check that game is completed
    assert game.state == "completed"


def test_game_reset():
    """Test game reset restores initial conditions."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add some pipes and score
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=400, width=50, gap_y=300, gap_size=150)
    
    # Make bird pass a pipe
    game.bird.x = 250
    game.step()
    
    # Change bird position to simulate gameplay
    game.bird.y = 400
    
    # Reset the game
    game.reset()
    
    # Check that everything is back to initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True


def test_deterministic_behavior():
    """Test that the game behaves deterministically."""
    # Create two identical games
    game1 = Game(400, 600, 0.5, 3.0)
    game2 = Game(400, 600, 0.5, 3.0)
    
    # Add same pipes to both games
    game1.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game2.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Take same actions in both games
    game1.flap()
    game2.flap()
    
    # Step both games
    game1.step()
    game2.step()
    
    # Check that states are identical
    state1 = game1.get_state()
    state2 = game2.get_state()
    
    assert state1 == state2