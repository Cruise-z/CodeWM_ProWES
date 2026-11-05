"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic behavior of the game mechanics
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply flap impulse
    bird.flap()
    
    # Velocity should change (negative because up is negative in screen coords)
    assert bird.vy < initial_velocity


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase (become more negative)
    assert bird.vy > initial_velocity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.y == initial_y + initial_velocity
    assert bird.vy == initial_velocity  # Velocity unchanged without gravity


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    # Move pipe
    dx = 2.0
    pipe.move(dx)
    
    # X position should decrease (moving left)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2  # Top of gap
    assert gap_bottom == 250 + 150 / 2  # Bottom of gap


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rect (from top to gap_top)
    expected_upper = (200, 0, 250, 175)  # (left, top, right, bottom)
    assert upper_rect == expected_upper
    
    # Lower pipe rect (from gap_bottom to bottom)
    expected_lower = (200, 425, 250, 600)  # (left, top, right, bottom)
    assert lower_rect == expected_lower


def test_game_initialization():
    """Test Game initialization with standard parameters."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test game step with no collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    initial_score = game.score
    initial_state = game.state
    
    # Step the game
    game.step()
    
    # Game should continue running
    assert game.state == initial_state
    # Score should not change
    assert game.score == initial_score
    # Bird should be alive
    assert game.bird.alive is True
    # Pipe should have moved
    assert game.pipes[0].x < 300


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_velocity = game.bird.vy
    
    # Perform flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy < initial_velocity


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and make some moves
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.flap()
    game.step()
    
    # Store original state
    original_bird_pos = (game.bird.x, game.bird.y)
    original_score = game.score
    
    # Reset the game
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    # Bird should be reset to initial position
    assert (game.bird.x, game.bird.y) == original_bird_pos
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test getting game state dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    state = game.get_state()
    
    assert "bird" in state
    assert "pipes" in state
    assert "score" in state
    assert "state" in state
    
    # Check bird state
    bird_state = state["bird"]
    assert bird_state["x"] == game.bird.x
    assert bird_state["y"] == game.bird.y
    assert bird_state["vy"] == game.bird.vy
    assert bird_state["alive"] == game.bird.alive
    assert bird_state["collided"] == game.bird.collided
    
    # Check other state values
    assert state["score"] == game.score
    assert state["state"] == game.state


def test_collision_detection():
    """Test collision detection between bird and boundaries."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Create bird at boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    
    # Test top boundary collision
    assert bird_hits_boundary(bird, 600) is True
    
    # Create bird within bounds
    bird.y = 300
    assert bird_hits_boundary(bird, 600) is False
    
    # Create bird below bottom
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True


def test_scoring_mechanics():
    """Test scoring when bird passes through pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Position bird to pass through pipe
    game.bird.x = 220  # After passing the pipe's edge
    game.bird.y = 200  # Within the gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should increase
    assert game.score == 1
    # Pipe should be marked as scored
    assert pipe.scored is True
    # Pipe should still be active
    assert pipe.active is True