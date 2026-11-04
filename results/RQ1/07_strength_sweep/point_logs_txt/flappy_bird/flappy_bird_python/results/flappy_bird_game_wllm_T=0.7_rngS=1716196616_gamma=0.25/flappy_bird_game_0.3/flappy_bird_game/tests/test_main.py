"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_velocity = bird.vy
    
    # Flap should change velocity
    bird.flap()
    assert bird.vy < initial_velocity
    
    # Flap again
    bird.flap()
    assert bird.vy < initial_velocity


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase (falling down)
    assert bird.vy > initial_velocity
    
    # Position should change accordingly
    expected_y = initial_y + bird.vy
    assert bird.y == expected_y


def test_bird_update_position():
    """Test Bird position update."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    
    # Position should change based on velocity
    expected_y = initial_y + initial_velocity
    assert bird.y == expected_y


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
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset bird
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    # Move pipe
    dx = -3.0
    pipe.move(dx)
    
    assert pipe.x == initial_x + dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200 - 150 / 2  # 125
    assert gap_bottom == 200 + 150 / 2  # 275


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 125  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 275  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching rectangles (edge case)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False  # Not considered intersecting


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Bird collides with upper pipe
    bird = Bird(x=320, y=100, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=300, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird does not collide with pipe
    bird = Bird(x=400, y=300, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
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
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['score'] == 0
    assert initial_state['state'] == 'running'
    assert initial_state['bird']['alive'] is True
    
    # Step the game
    game.step()
    
    # State should have changed
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert state['bird']['alive'] is True


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    initial_velocity = game.bird.vy
    
    # Flap
    game.flap()
    
    # Velocity should decrease (upward motion)
    assert game.bird.vy < initial_velocity


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 120
    game.bird.y = 250
    
    # Step until collision
    while game.state == 'running':
        game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 150  # Past the pipe's right edge
    game.bird.y = 300  # In the gap
    
    # Step multiple times to trigger scoring
    for _ in range(10):
        game.step()
        if game.state != 'running':
            break
    
    # Should have scored
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    game.bird.x = 150
    game.bird.y = 300
    
    # Step to score
    for _ in range(10):
        game.step()
        if game.state != 'running':
            break
    
    # Store initial state
    initial_score = game.score
    initial_bird_x = game.bird.x
    initial_bird_y = game.bird.y
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.x == initial_bird_x
    assert game.bird.y == initial_bird_y
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=-100, width=60, gap_y=300, gap_size=150)
    
    # Step until pipe is removed and no pipes remain
    while len(game.pipes) > 0:
        game.step()
    
    # Game should be completed
    assert game.state == 'completed'


def test_game_deterministic_behavior():
    """Test that game behavior is deterministic."""
    # Create two identical games
    game1 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game2 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add same pipes to both
    game1.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game2.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Take same actions
    game1.flap()
    game2.flap()
    
    # Step both games
    game1.step()
    game2.step()
    
    # States should be identical
    state1 = game1.get_state()
    state2 = game2.get_state()
    
    assert state1['score'] == state2['score']
    assert state1['state'] == state2['state']
    assert state1['bird']['x'] == state2['bird']['x']
    assert state1['bird']['y'] == state2['bird']['y']
    assert state1['bird']['vy'] == state2['bird']['vy']
    
    # Check pipe states too
    assert len(state1['pipes']) == len(state2['pipes'])
    if len(state1['pipes']) > 0:
        assert state1['pipes'][0]['x'] == state2['pipes'][0]['x']