"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game mechanics
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.vy == 0.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that flap applies the correct impulse to bird velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Default flap impulse should be -8.0
    bird.flap()
    assert bird.vy == -8.0
    
    # Flapping again should reset velocity
    bird.flap()
    assert bird.vy == -8.0


def test_bird_apply_gravity():
    """Test that gravity correctly affects bird velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    gravity = 0.5
    
    bird.apply_gravity(gravity)
    assert bird.vy == 0.5
    
    bird.apply_gravity(gravity)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test that bird position updates correctly with velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial state
    assert bird.x == 100.0
    assert bird.y == 300.0
    
    # Update with velocity
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == 305.0
    
    # Update again
    bird.update_position()
    assert bird.y == 310.0


def test_bird_bounds():
    """Test that bird bounds calculation is correct."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test that bird reset restores initial state."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Change state
    bird.vy = 5.0
    bird.collided = True
    bird.alive = False
    
    # Reset
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200.0
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that pipe moves horizontally correctly."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    pipe.move(-3.0)
    assert pipe.x == 197.0
    
    pipe.move(-3.0)
    assert pipe.x == 194.0


def test_pipe_gap_bounds():
    """Test that pipe gap bounds are calculated correctly."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2  # 175.0
    assert gap_bottom == 250 + 150 / 2  # 325.0


def test_pipe_body_regions():
    """Test that pipe body regions are calculated correctly."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe rect (from top to gap_top)
    assert upper_rect[0] == 200.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 250.0  # right
    assert upper_rect[3] == 175.0  # bottom
    
    # Lower pipe rect (from gap_bottom to world_height)
    assert lower_rect[0] == 200.0  # left
    assert lower_rect[1] == 325.0  # top
    assert lower_rect[2] == 250.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_bird_boundary():
    """Test boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=210.0, y=150.0, width=30, height=20)
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=210.0, y=350.0, width=30, height=20)
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_pipe_no_collision():
    """Test bird not colliding with pipe when passing through gap."""
    bird = Bird(x=210.0, y=250.0, width=30, height=20)
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    # Bird passes through gap safely
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test that Game initializes with correct default values."""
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
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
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
    
    # Initial state
    state = game.get_state()
    assert state["state"] == "running"
    assert state["score"] == 0
    
    # Step forward
    game.step()
    
    # Should still be running
    state = game.get_state()
    assert state["state"] == "running"
    assert state["score"] == 0


def test_game_step_with_pipes():
    """Test basic game step with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state["state"] == "running"
    assert state["score"] == 0
    
    # Step forward
    game.step()
    
    # Pipe should have moved
    assert game.pipes[0].x == 197.0  # 200 - 3.0
    
    # Game should still be running
    state = game.get_state()
    assert state["state"] == "running"


def test_game_flap():
    """Test bird flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0


def test_game_scoring():
    """Test that scoring works correctly when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move pipe so bird can pass through
    pipe.move(-200.0)  # Move far left so bird can pass
    
    # Initial state
    assert game.score == 0
    
    # Step until bird passes the pipe
    for _ in range(20):
        game.step()
    
    # Score should increase
    assert game.score == 1


def test_game_collision():
    """Test that game detects collisions correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that bird will hit
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 110
    game.bird.y = 200
    
    # Step until collision occurs
    game.step()
    
    # Game should be over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_reset():
    """Test that game reset works correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.score = 5
    
    # Modify bird state
    game.bird.vy = 5.0
    game.bird.alive = False
    
    # Reset
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test that game completes when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    pipe.move(-400)  # Move pipe completely off screen
    
    # Step until pipe is removed
    game.step()
    
    # Game should be completed
    assert game.state == "completed"