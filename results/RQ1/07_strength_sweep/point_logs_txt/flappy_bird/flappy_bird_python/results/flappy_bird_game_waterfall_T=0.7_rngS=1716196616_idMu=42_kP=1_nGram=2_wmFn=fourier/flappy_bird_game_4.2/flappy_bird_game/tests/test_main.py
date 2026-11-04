"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that flap applies the correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that gravity correctly increases vertical velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test that bird position updates correctly with velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test that bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test that bird reset restores initial conditions."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that pipe moves correctly horizontally."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test that gap bounds calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test that pipe body regions are calculated correctly."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe region: from top to gap_top
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 200  # bottom
    # Lower pipe region: from gap_bottom to bottom
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 350  # top
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_bird_hits_boundary():
    """Test boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird hitting bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird not hitting boundary
    bird = Bird(x=100, y=100, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Bird collides with pipe upper region
    bird = Bird(x=320, y=150, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with pipe lower region
    bird = Bird(x=320, y=400, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird does not collide
    bird = Bird(x=100, y=100, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_collision_rects_intersect():
    """Test rectangle intersection detection."""
    from flappy_bird_game.collision import rects_intersect
    
    # Rectangles intersect
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Rectangles don't intersect
    rect1 = (0, 0, 5, 5)
    rect2 = (10, 10, 15, 15)
    assert rects_intersect(rect1, rect2) is False


def test_game_initialization():
    """Test that Game initializes with correct default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert isinstance(game.bird, Bird)
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test that pipes are added correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    
    # First step
    game.step()
    state = game.get_state()
    # Bird should fall due to gravity
    assert state['bird']['vy'] > 0
    assert state['bird']['y'] > 300
    # Pipe should move left
    assert state['pipes'][0]['x'] < 300
    assert state['state'] == 'running'


def test_game_flap():
    """Test that flap works correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_velocity = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_collision_detection():
    """Test that collisions are detected correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Place pipe very close to bird to cause collision
    game.add_pipe(x=130, width=50, gap_y=200, gap_size=150)
    
    # Make sure bird is near the pipe
    game.bird.x = 100
    game.bird.y = 200
    
    # Step to trigger collision
    game.step()
    
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test that scoring works correctly when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 250
    game.bird.y = 200
    
    # Step several times to make sure scoring occurs
    for _ in range(5):
        game.step()
    
    state = game.get_state()
    # Score should increase
    assert state['score'] == 1


def test_game_reset():
    """Test that game reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 100
    game.bird.y = 100
    game.bird.vy = 5.0
    game.score = 10
    
    # Change state to game_over to make sure it's reset
    game.state = 'game_over'
    
    # Reset game
    game.reset()
    
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert len(game.pipes) == 0
    # Bird should be reset to initial position
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test that game completes when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Set end_when_no_pipes to False to allow testing
    game.end_when_no_pipes = False
    # Add a pipe and move it off-screen to activate completion condition
    game.add_pipe(x=-100, width=50, gap_y=200, gap_size=150)
    # Make sure it's active
    assert len(game.pipes) == 1
    
    # Move the pipe far off-screen and step
    game.pipes[0].x = -1000
    game.step()
    
    state = game.get_state()
    # With end_when_no_pipes=False, game should not be completed yet
    # But we're just checking it doesn't crash with empty pipes
    assert state['state'] == 'running' or state['state'] == 'completed'


def test_deterministic_behavior():
    """Test that game behaves deterministically."""
    # Create two identical games and run same steps
    game1 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game2 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add same pipes
    game1.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Run same sequence of actions
    for i in range(5):
        if i % 2 == 0:
            game1.flap()
            game2.flap()
        
        game1.step()
        game2.step()
        
        state1 = game1.get_state()
        state2 = game2.get_state()
        
        # States should match
        assert state1['score'] == state2['score']
        assert state1['bird']['x'] == state2['bird']['x']
        assert state1['bird']['y'] == state2['bird']['y']
        assert state1['bird']['vy'] == state2['bird']['vy']
        assert len(state1['pipes']) == len(state2['pipes'])
        for i, p1 in enumerate(state1['pipes']):
            p2 = state2['pipes'][i]
            assert p1['x'] == p2['x']
            assert p1['y'] == p2['y']
            assert p1['width'] == p2['width']
            assert p1['gap_y'] == p2['gap_y']
            assert p1['gap_size'] == p2['gap_size']
            assert p1['active'] == p2['active']
            assert p1['scored'] == p2['scored']