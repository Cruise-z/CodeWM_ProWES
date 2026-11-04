"""
Tests for the Flappy Bird game implementation.
These tests cover the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe, rects_intersect


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    bird.update_position()
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    bird.reset(x=200.0, y=400.0)
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and basic properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    expected_upper_bottom = 250 - 150 / 2
    expected_lower_top = 250 + 150 / 2
    assert upper_rect == (300.0, 0.0, 360.0, expected_upper_bottom)
    assert lower_rect == (300.0, expected_lower_top, 360.0, 600.0)


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    a = (0, 0, 10, 10)
    b = (15, 15, 25, 25)
    assert rects_intersect(a, b) is False
    
    # Intersecting rectangles
    a = (0, 0, 10, 10)
    b = (5, 5, 15, 15)
    assert rects_intersect(a, b) is True
    
    # Touching edges
    a = (0, 0, 10, 10)
    b = (10, 0, 20, 10)
    assert rects_intersect(a, b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    world_height = 600
    
    # Inside boundaries - should not collide
    assert bird_hits_boundary(bird, world_height) is False
    
    # Hit top boundary
    bird.y = -10.0
    assert bird_hits_boundary(bird, world_height) is True
    
    # Hit bottom boundary
    bird.y = world_height - bird.height + 10
    assert bird_hits_boundary(bird, world_height) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    
    # Not colliding with pipe body
    bird.y = 350.0  # Above gap
    assert bird_hits_pipe(bird, pipe, world_height) is False
    
    bird.y = 200.0  # Below gap
    assert bird_hits_pipe(bird, pipe, world_height) is False
    
    # Colliding with upper pipe
    bird.y = 200.0
    bird.x = 120.0  # Inside pipe horizontally
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Colliding with lower pipe
    bird.y = 350.0
    bird.x = 120.0  # Inside pipe horizontally
    assert bird_hits_pipe(bird, pipe, world_height) is True


def test_game_initialization():
    """Test Game initialization and basic properties."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird is not None


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_no_pipes():
    """Test stepping through game with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add bird at known position
    bird = game.bird
    bird.y = 300.0
    bird.vy = 0.0
    
    initial_y = bird.y
    initial_vy = bird.vy
    initial_score = game.score
    initial_state = game.state
    
    game.step()
    
    # Verify bird has moved due to gravity
    assert bird.y == initial_y + initial_vy + game.gravity
    assert bird.vy == initial_vy + game.gravity
    assert game.score == initial_score
    assert game.state == initial_state


def test_game_flap():
    """Test flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    bird = game.bird
    
    initial_vy = bird.vy
    game.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and flap
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.flap()
    
    # Modify state
    game.score = 5
    game.state = 'game_over'
    bird = game.bird
    bird.y = 400.0
    bird.alive = False
    
    game.reset()
    
    # Verify reset state
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'
    assert bird.y == 300.0  # Default bird position
    assert bird.alive is True
    assert bird.collided is False


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    state = game.get_state()
    
    assert 'score' in state
    assert 'game_state' in state
    assert 'bird' in state
    assert 'pipes' in state
    assert state['score'] == 0
    assert state['game_state'] == 'running'


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that the bird can pass
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird at the trailing edge of the pipe (before scoring)
    bird = game.bird
    bird.y = 300.0
    bird.x = 360.0  # Just after the pipe
    
    # Step to trigger scoring logic
    game.step()
    
    # Bird should have passed the pipe but not yet scored
    assert game.score == 0
    assert pipe.scored is False
    
    # Move bird past the pipe (to right side of pipe)
    bird.x = 370.0  # After the pipe
    
    # Step to trigger scoring logic
    game.step()
    
    # Now bird should have scored
    assert game.score == 1
    assert pipe.scored is True


def test_game_game_over_collision():
    """Test game over when bird collides."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit pipe
    bird = game.bird
    bird.y = 350.0  # Inside the lower pipe region
    bird.x = 330.0  # Inside the pipe horizontally
    
    # Step to trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert bird.collided is True


def test_game_game_over_boundaries():
    """Test game over when bird hits boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    bird = game.bird
    bird.y = -10.0  # Above top boundary
    
    # Step to trigger boundary collision
    game.step()
    
    assert game.state == 'game_over'
    assert bird.collided is True


def test_game_completion_no_active_pipes():
    """Test game completion when configured and no active pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe, then move it off screen
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    pipe.x = -60  # Off-screen to the left
    
    # Step to trigger completion check
    game.step()
    
    assert game.state == 'completed'