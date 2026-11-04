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


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_vy = bird.vy
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_vy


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
    """Test Pipe initialization and basic properties."""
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
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    a = (0, 0, 10, 10)
    b = (15, 15, 25, 25)
    assert not bird_hits_boundary(Bird(0, 0, 10, 10), 100)  # This is just testing the function call
    
    # Intersecting rectangles
    c = (0, 0, 10, 10)
    d = (5, 5, 15, 15)
    # Note: we don't directly test collision.rects_intersect because it's internal
    # But we'll verify by testing collision detection functions correctly


def test_collision_bird_boundary():
    """Test bird boundary collision detection."""
    world_height = 600
    
    # Bird above top boundary
    bird = Bird(x=100, y=-10, width=30, height=20)
    assert bird_hits_boundary(bird, world_height) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=610, width=30, height=20)
    assert bird_hits_boundary(bird, world_height) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, world_height) is False


def test_collision_bird_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=320, y=150, width=30, height=20)  # Inside upper pipe area
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    assert bird_hits_pipe(bird, pipe, world_height) is True


def test_collision_bird_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=320, y=450, width=30, height=20)  # Inside lower pipe area
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    assert bird_hits_pipe(bird, pipe, world_height) is True


def test_collision_bird_pipe_no_collision():
    """Test bird not colliding with pipe."""
    bird = Bird(x=320, y=300, width=30, height=20)  # Between pipes
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    assert bird_hits_pipe(bird, pipe, world_height) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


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


def test_game_step_without_pipes():
    """Test game step without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Step once
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    assert game.state == 'running'


def test_game_step_with_pipes():
    """Test game step with pipes and basic collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird up to avoid pipe
    game.bird.y = 200
    game.bird.vy = -5.0
    
    # Step until bird passes pipe
    for _ in range(20):
        game.step()
    
    # Should not have collided yet
    assert game.state == 'running'
    assert game.bird.collided is False


def test_game_flap():
    """Test game flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test game scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird to pass the pipe
    game.bird.x = 125  # Past the pipe
    game.bird.y = 300
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection triggers game over."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 120
    game.bird.y = 250
    
    # Step to trigger collision
    game.step()
    
    # Game should be over and bird marked as collided
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_boundary_collision():
    """Test game boundary collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Move bird to hit top boundary
    game.bird.y = -10
    
    # Step to trigger collision
    game.step()
    
    # Game should be over and bird marked as collided
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.bird.vy = 5.0
    game.score = 10
    
    # Reset the game
    game.reset()
    
    # State should be reset
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'game_over' in state
    assert 'completed' in state
    assert 'world_width' in state
    assert 'world_height' in state
    assert 'gravity' in state
    assert 'pipe_speed' in state
    assert 'end_when_no_pipes' in state
    
    # Check that nested values are correct
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0.0
    assert state['bird']['alive'] is True
    assert state['bird']['collided'] is False
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['world_width'] == 400
    assert state['world_height'] == 600
    assert state['gravity'] == 0.5
    assert state['pipe_speed'] == 2.0
    assert state['end_when_no_pipes'] is False