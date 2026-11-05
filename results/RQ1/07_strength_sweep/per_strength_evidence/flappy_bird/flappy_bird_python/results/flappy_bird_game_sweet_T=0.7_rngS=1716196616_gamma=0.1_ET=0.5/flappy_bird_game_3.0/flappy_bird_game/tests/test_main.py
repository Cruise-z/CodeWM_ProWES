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
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    bird.apply_gravity(0.5)
    assert bird.vy == initial_vy + 0.5
    assert bird.y == initial_y + bird.vy


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    
    initial_x = bird.x
    initial_y = bird.y
    
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + 5.0


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rectangle (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    
    # Lower pipe rectangle (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert not bird_hits_boundary.__code__.co_consts  # Just testing import works
    
    # Intersecting rectangles
    rect_c = (0, 0, 10, 10)
    rect_d = (5, 5, 15, 15)
    # Note: We're importing the actual function from the module
    from flappy_bird_game.collision import rects_intersect
    assert rects_intersect(rect_c, rect_d) is True
    
    # Edge touching
    rect_e = (0, 0, 10, 10)
    rect_f = (10, 0, 20, 10)
    assert rects_intersect(rect_e, rect_f) is True


def test_collision_bird_boundary():
    """Test bird-boundary collision detection."""
    bird = Bird(x=100, y=300, width=30, height=20)
    world_height = 600
    
    # Inside boundaries - no collision
    assert not bird_hits_boundary(bird, world_height)
    
    # Top boundary collision
    bird.y = -10
    assert bird_hits_boundary(bird, world_height)
    
    # Bottom boundary collision
    bird.y = world_height
    assert bird_hits_boundary(bird, world_height)


def test_collision_bird_pipe_upper():
    """Test bird collision with upper pipe."""
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=250, gap_size=150)
    
    # Bird above gap - should collide with upper pipe
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, 600)
    
    # Bird below gap - should not collide with upper pipe
    bird.y = 300
    assert not bird_hits_pipe(bird, pipe, 600)


def test_collision_bird_pipe_lower():
    """Test bird collision with lower pipe."""
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=250, gap_size=150)
    
    # Bird below gap - should collide with lower pipe
    bird.y = 400
    assert bird_hits_pipe(bird, pipe, 600)
    
    # Bird above gap - should not collide with lower pipe
    bird.y = 200
    assert not bird_hits_pipe(bird, pipe, 600)


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100  # Default bird position
    assert game.bird.y == 300  # Default bird position


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test game step without any collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird up slightly to avoid immediate collision
    game.bird.y = 250
    
    initial_score = game.score
    initial_pipe_x = game.pipes[0].x
    
    game.step()
    
    # Score should not change
    assert game.score == initial_score
    # Pipe should have moved
    assert game.pipes[0].x < initial_pipe_x
    # Bird should have fallen due to gravity
    assert game.bird.y > 300
    # Game should still be running
    assert game.state == 'running'


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_vy = game.bird.vy
    game.flap()
    
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 150
    game.bird.y = 250
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_boundary_collision():
    """Test game boundary collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Move bird outside bottom boundary
    game.bird.y = 650
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring logic."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 180  # Past the pipe's right edge
    
    # Step until score is updated
    while game.score == 0:
        game.step()
    
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird and score
    game.bird.y = 250
    game.step()
    
    # Reset the game
    game.reset()
    
    # Check that game state is reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    assert 'score' in state
    assert 'game_over' in state
    assert 'bird' in state
    assert 'pipes' in state
    assert 'world_width' in state
    assert 'world_height' in state
    assert 'gravity' in state
    assert 'pipe_speed' in state
    assert 'state' in state
    assert state['state'] == 'running'
    assert state['score'] == 0
    assert state['game_over'] is False
    assert len(state['pipes']) == 1
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    assert 'alive' in state['bird']
    assert 'collided' in state['bird']