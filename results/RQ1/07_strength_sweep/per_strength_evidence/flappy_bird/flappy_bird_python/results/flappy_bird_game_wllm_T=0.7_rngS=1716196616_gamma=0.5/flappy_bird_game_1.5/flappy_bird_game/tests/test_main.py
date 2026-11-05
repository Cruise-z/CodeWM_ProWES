"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_game_initialization():
    """Test that Game initializes correctly with given parameters."""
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
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_bird_initialization_and_reset():
    """Test Bird initialization and reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    
    # Test reset
    bird.reset(x=50, y=200)
    assert bird.x == 50
    assert bird.y == 200
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap should apply impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse is -8.0
    
    # Second flap should not change velocity (no double-flap in this implementation)
    bird.flap()
    assert bird.vy == -8.0


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.5


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Start with zero velocity
    bird.update_position()
    assert bird.x == 100
    assert bird.y == 300
    
    # Set velocity and update
    bird.vy = 5.0
    bird.update_position()
    assert bird.x == 100
    assert bird.y == 305


def test_bird_boundaries():
    """Test Bird boundary collision detection."""
    bird = Bird(x=100, y=0, width=30, height=20)  # At top boundary
    
    # Test top boundary collision
    assert bird.bounds() == (100, 0, 130, 20)
    
    # Test bottom boundary collision
    bird.y = 580  # Near bottom
    assert bird.bounds() == (100, 580, 130, 600)


def test_pipe_initialization():
    """Test Pipe initialization."""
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
    
    # Move pipe left by 3 units
    pipe.move(-3)
    assert pipe.x == 197
    
    # Move again
    pipe.move(-3)
    assert pipe.x == 194


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rect (from top to gap_top)
    assert upper_rect == (200, 0, 250, 175)
    
    # Lower pipe rect (from gap_bottom to bottom)
    assert lower_rect == (200, 325, 250, 600)


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initially game should be running
    assert game.state == "running"
    
    # Step the game
    game.step()
    
    # Should still be running
    assert game.state == "running"
    assert game.score == 0


def test_game_step_with_pipes():
    """Test game step with pipes present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Step the game
    game.step()
    
    # The pipe should have moved
    assert game.pipes[0].x == 197  # 200 - 3 (pipe_speed)
    
    # Bird should have fallen due to gravity
    assert game.bird.y > 300  # Initial y was 300


def test_game_flap():
    """Test game flap method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initially bird should have zero velocity
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Bird should now have negative velocity (upward)
    assert game.bird.vy == -8.0


def test_game_collision_detection():
    """Test game collision detection logic."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 110
    game.bird.y = 250
    
    # Step to trigger collision
    game.step()
    
    # Game should be over due to collision
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 120  # Past pipe x=100
    game.bird.y = 300
    
    # Step to trigger scoring
    game.step()
    
    # Score should increase
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    game.bird.x = 120
    game.step()
    
    # Verify state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == "running"
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default bird start position
    assert game.bird.y == 300  # Default bird start position


def test_game_get_state():
    """Test game get_state method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    expected_keys = {"score", "game_over", "completed", "bird", "pipes"}
    assert set(state.keys()) >= expected_keys
    
    # Check bird state
    bird_state = state["bird"]
    assert bird_state["x"] == 100
    assert bird_state["y"] == 300
    assert bird_state["vy"] == 0
    assert bird_state["alive"] is True
    
    # Check pipes state
    assert state["pipes"] == []
    
    # Check game state
    assert state["score"] == 0
    assert state["game_over"] is False
    assert state["completed"] is False