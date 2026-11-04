"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird apply_gravity functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird update_position functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_velocity = bird.vy
    bird.update_position()
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=30)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    bird.vy = 5
    bird.alive = False
    bird.collided = True
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization with default values."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe move functionality."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap_bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body_regions calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 125  # bottom (200 - 150/2)
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 375  # top (200 + 150/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_bird_hits_boundary():
    """Test collision detection with world boundaries."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird hitting bottom boundary
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hitting top boundary
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird not hitting boundaries
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_rects_intersect():
    """Test rectangle intersection detection."""
    from flappy_bird_game.collision import rects_intersect
    
    # Rectangles intersecting
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Rectangles not intersecting
    rect1 = (0, 0, 5, 5)
    rect2 = (10, 10, 15, 15)
    assert rects_intersect(rect1, rect2) is False
    
    # Rectangles sharing edges (not intersecting)
    rect1 = (0, 0, 5, 5)
    rect2 = (5, 0, 10, 5)
    assert rects_intersect(rect1, rect2) is False


def test_collision_bird_hits_pipe():
    """Test collision detection between bird and pipe."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Bird collides with upper pipe
    bird = Bird(x=100, y=100, width=30, height=30)
    pipe = Pipe(x=90, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=100, y=400, width=30, height=30)
    pipe = Pipe(x=90, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird does not collide with pipe (above gap)
    bird = Bird(x=100, y=150, width=30, height=30)
    pipe = Pipe(x=90, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird does not collide with pipe (below gap)
    bird = Bird(x=100, y=300, width=30, height=30)
    pipe = Pipe(x=90, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization with default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test Game add_pipe method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test Game step method when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_y = game.bird.y
    initial_velocity = game.bird.vy
    
    # Step the game forward
    game.step()
    
    # Bird should fall due to gravity
    expected_velocity = initial_velocity + game.gravity
    expected_y = initial_y + expected_velocity
    assert game.bird.y == expected_y
    assert game.bird.vy == expected_velocity
    assert game.state == 'running'


def test_game_step_with_pipe_collision():
    """Test Game step method when bird collides with a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 150
    game.bird.y = 150
    
    # Step the game forward
    game.step()
    
    # Game should be over due to collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_boundary_collision():
    """Test Game step method when bird hits a boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird to hit bottom boundary
    game.bird.y = 600
    
    # Step the game forward
    game.step()
    
    # Game should be over due to boundary collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test Game step method scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Move bird past the pipe (but before it's scored)
    game.bird.x = 170
    game.bird.y = 200
    
    # Step the game forward
    game.step()
    
    # Bird should not be scored yet
    assert game.score == 0
    assert pipe.scored is False
    
    # Move bird past the pipe (now it should score)
    game.bird.x = 200
    game.bird.y = 200
    
    # Step the game forward
    game.step()
    
    # Bird should now be scored
    assert game.score == 1
    assert pipe.scored is True


def test_game_flap():
    """Test Game flap method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_velocity = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_reset():
    """Test Game reset method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.bird.vy = 5
    game.bird.alive = False
    game.bird.collided = True
    game.score = 10
    
    # Reset the game
    game.reset()
    
    # Check that game state is reset
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test Game get_state method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    
    # Add a pipe and score
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 350
    game.bird.y = 200
    game.step()  # This should score the pipe
    
    state = game.get_state()
    assert state['score'] == 1
    assert state['state'] == 'running'


def test_game_completion():
    """Test Game completion when no active pipes and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    pipe = game.add_pipe(x=-100, width=50, gap_y=200, gap_size=150)
    pipe.active = False  # Mark as inactive
    
    # Step the game forward
    game.step()
    
    # Game should be completed since there are no active pipes
    assert game.state == 'completed'