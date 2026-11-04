"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.flap_impulse == -8.0
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    
    # After flap
    bird.flap()
    assert bird.vy == -8.0
    
    # Second flap should not change velocity (as per design)
    bird.flap()
    assert bird.vy == -8.0


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    # Apply gravity again
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0
    
    # Update again
    bird.update_position()
    assert bird.y == 310.0


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    
    # Reset
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and basic properties."""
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
    
    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 197.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe region
    assert upper_rect[0] == 200  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 250  # right
    assert upper_rect[3] == 175  # bottom (gap_top)
    
    # Lower pipe region
    assert lower_rect[0] == 200  # left
    assert lower_rect[1] == 325  # top (gap_bottom)
    assert lower_rect[2] == 250  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_bird_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    result = bird_hits_boundary(bird, 600)
    assert result is False


def test_collision_bird_pipe_upper():
    """Test bird collision with upper pipe."""
    bird = Bird(x=100, y=100, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=250, gap_size=150)
    
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is True


def test_collision_bird_pipe_lower():
    """Test bird collision with lower pipe."""
    bird = Bird(x=100, y=500, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=250, gap_size=150)
    
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is True


def test_collision_bird_pipe_safe():
    """Test bird safely passing through pipe gap."""
    bird = Bird(x=100, y=250, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=250, gap_size=150)
    
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is False


def test_game_initialization():
    """Test Game initialization and basic properties."""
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
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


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


def test_game_step_without_collision():
    """Test game step without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Step multiple times
    for _ in range(5):
        game.step()
    
    # Check that the pipe moved and no collision occurred
    assert game.pipes[0].x == 200 - 3.0 * 5  # 185.0
    assert game.state == 'running'


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initially bird's velocity should be zero
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Bird should now have negative velocity
    assert game.bird.vy == -8.0


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird to collide with pipe
    game.bird.x = 100
    game.bird.y = 100
    
    # Step to trigger collision
    game.step()
    
    # Game should be over due to collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 250  # Past pipe x=200
    game.bird.y = 250  # In gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.bird.x = 250
    game.bird.y = 250
    game.step()  # This should score
    
    # Verify score
    assert game.score == 1
    
    # Reset game
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default position
    assert game.bird.y == 300  # Default position


def test_game_completion():
    """Test game completion when no active pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that moves off-screen
    game.add_pipe(x=-50, width=50, gap_y=250, gap_size=150)
    
    # Move game forward until pipe is removed
    for _ in range(20):
        game.step()
    
    # Game should be completed if end_when_no_pipes is True
    assert game.state == 'completed'